package com.tjtest.backend.interfaces.dto;

import com.tjtest.backend.domain.Message;

import java.util.List;

import static com.tjtest.backend.interfaces.dto.utils.FormatUtils.formatDateTime;

public record MessageResponse(
    Long id,
    Long solicitationId,
    String senderId,
    String senderUsername,
    String content,
    String sentAt,
    List<AttachmentResponse> attachments
) {
    public static MessageResponse fromDomain(Message message, List<AttachmentResponse> attachments) {
        return new MessageResponse(
            message.getId(),
            message.getSolicitationId(),
            message.getSenderId(),
            message.getSenderUsername(),
            message.getContent(),
            formatDateTime(message.getSentAt()),
            attachments
        );
    }
}
