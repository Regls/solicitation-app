package com.tjtest.backend.application.message;

import com.tjtest.backend.domain.Message;
import com.tjtest.backend.domain.MessageAttachmentRepository;
import com.tjtest.backend.domain.MessageRepository;
import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;
import com.tjtest.backend.exception.BusinessException;
import com.tjtest.backend.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageQueryService {

    private final MessageRepository messageRepository;
    private final MessageAttachmentRepository attachmentRepository;
    private final SolicitationRepository solicitationRepository;

    public MessageQueryService(MessageRepository messageRepository, MessageAttachmentRepository attachmentRepository, SolicitationRepository solicitationRepository) {
        this.messageRepository = messageRepository;
        this.attachmentRepository = attachmentRepository;
        this.solicitationRepository = solicitationRepository;
    }

    public List<Message> findBySolicitationId(Long solicitationId, String requesterId, String requesterUsername, String requesterEmail) {
        Solicitation solicitation = solicitationRepository.findById(solicitationId)
                .orElseThrow(() -> new ResourceNotFoundException("Solicitation not found"));

        boolean isApplicant = requesterEmail.equals(solicitation.getApplicant());
        boolean isAssigned = solicitation.getAssigned() != null
                && requesterUsername.equals(solicitation.getAssigned().split(" : ")[0]);

        if (!isApplicant && !isAssigned) throw new BusinessException("You are not a participant of this solicitation");

        return messageRepository.findBySolicitationId(solicitationId);
    }

    public List<com.tjtest.backend.domain.MessageAttachment> findAttachmentsByMessageId(Long messageId) {
        return attachmentRepository.findByMessageId(messageId);
    }
}
