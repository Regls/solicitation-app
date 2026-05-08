package com.tjtest.backend.infrastructure.mapper;

import com.tjtest.backend.domain.MessageAttachment;
import com.tjtest.backend.infrastructure.persistence.MessageAttachmentEntity;

public class MessageAttachmentMapper {

    public static MessageAttachment toDomain(MessageAttachmentEntity entity) {
        return new MessageAttachment(entity.getId(), entity.getMessageId(), entity.getFileName(), entity.getFileKey(), entity.getFileType());
    }

    public static MessageAttachmentEntity toEntity(MessageAttachment attachment) {
        MessageAttachmentEntity entity = new MessageAttachmentEntity();
        entity.setId(attachment.getId());
        entity.setMessageId(attachment.getMessageId());
        entity.setFileName(attachment.getFileName());
        entity.setFileKey(attachment.getFileKey());
        entity.setFileType(attachment.getFileType());
        return entity;
    }
}
