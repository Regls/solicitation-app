package com.tjtest.backend.infrastructure.mapper;

import com.tjtest.backend.domain.Message;
import com.tjtest.backend.infrastructure.persistence.message.MessageEntity;

public class MessageMapper {

    public static Message toDomain(MessageEntity entity) {
        return new Message(entity.getId(), entity.getSolicitationId(), entity.getSenderId(), entity.getSenderUsername(), entity.getContent(), entity.getSentAt());
    }

    public static MessageEntity toEntity(Message message) {
        MessageEntity entity = new MessageEntity();
        entity.setId(message.getId());
        entity.setSolicitationId(message.getSolicitationId());
        entity.setSenderId(message.getSenderId());
        entity.setSenderUsername(message.getSenderUsername());
        entity.setContent(message.getContent());
        entity.setSentAt(message.getSentAt());
        return entity;
    }
}
