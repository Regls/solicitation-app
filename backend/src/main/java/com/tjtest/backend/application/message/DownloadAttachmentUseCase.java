package com.tjtest.backend.application.message;

import com.tjtest.backend.domain.MessageAttachment;
import com.tjtest.backend.domain.MessageAttachmentRepository;
import com.tjtest.backend.exception.ResourceNotFoundException;
import com.tjtest.backend.infrastructure.storage.LocalStorageService;
import org.springframework.stereotype.Service;

@Service
public class DownloadAttachmentUseCase {

    private final MessageAttachmentRepository attachmentRepository;
    private final LocalStorageService storageService;

    public DownloadAttachmentUseCase(MessageAttachmentRepository attachmentRepository, LocalStorageService storageService) {
        this.attachmentRepository = attachmentRepository;
        this.storageService = storageService;
    }

    public MessageAttachment findByFileKey(String fileKey) {
        return attachmentRepository.findByFileKey(fileKey)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));
    }

    public byte[] loadFile(String fileKey) {
        return storageService.load(fileKey);
    }
}
