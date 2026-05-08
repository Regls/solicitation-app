package com.tjtest.backend.interfaces.dto;

import com.tjtest.backend.domain.MessageAttachment;

public record AttachmentResponse(
    Long id,
    String fileName,
    String fileKey,
    String fileType
) {
    public static AttachmentResponse fromDomain(MessageAttachment attachment) {
        return new AttachmentResponse(attachment.getId(), attachment.getFileName(), attachment.getFileKey(), attachment.getFileType());
    }
}
