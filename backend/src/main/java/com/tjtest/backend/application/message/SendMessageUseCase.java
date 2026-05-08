package com.tjtest.backend.application.message;

import com.tjtest.backend.domain.Message;
import com.tjtest.backend.domain.MessageAttachment;
import com.tjtest.backend.domain.MessageAttachmentRepository;
import com.tjtest.backend.domain.MessageRepository;
import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;
import com.tjtest.backend.exception.BusinessException;
import com.tjtest.backend.exception.ResourceNotFoundException;
import com.tjtest.backend.infrastructure.storage.LocalStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SendMessageUseCase {

    private final MessageRepository messageRepository;
    private final MessageAttachmentRepository attachmentRepository;
    private final SolicitationRepository solicitationRepository;
    private final LocalStorageService storageService;

    public SendMessageUseCase(MessageRepository messageRepository,
                              MessageAttachmentRepository attachmentRepository,
                              SolicitationRepository solicitationRepository,
                              LocalStorageService storageService) {
        this.messageRepository = messageRepository;
        this.attachmentRepository = attachmentRepository;
        this.solicitationRepository = solicitationRepository;
        this.storageService = storageService;
    }

    public Message execute(Long solicitationId, String senderId, String senderUsername, String senderEmail, String content, MultipartFile file) {
        Solicitation solicitation = solicitationRepository.findById(solicitationId)
                .orElseThrow(() -> new ResourceNotFoundException("Solicitation not found"));

        boolean isApplicant = senderEmail.equals(solicitation.getApplicant());
        boolean isAssigned = solicitation.getAssigned() != null
                && senderUsername.equals(solicitation.getAssigned().split(" : ")[0]);

        if (!isApplicant && !isAssigned) throw new BusinessException("You are not a participant of this solicitation");

        String messageContent = (content != null && !content.isBlank()) ? content : "";
        Message saved = messageRepository.save(Message.create(solicitationId, senderId, senderUsername, messageContent));

        if (file != null && !file.isEmpty()) {
            String fileKey = storageService.store(file);
            attachmentRepository.save(MessageAttachment.create(saved.getId(), file.getOriginalFilename(), fileKey, file.getContentType()));
        }

        return saved;
    }
}
