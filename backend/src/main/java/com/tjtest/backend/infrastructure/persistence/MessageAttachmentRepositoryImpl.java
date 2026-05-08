package com.tjtest.backend.infrastructure.persistence;

import com.tjtest.backend.domain.MessageAttachment;
import com.tjtest.backend.domain.MessageAttachmentRepository;
import com.tjtest.backend.infrastructure.mapper.MessageAttachmentMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class MessageAttachmentRepositoryImpl implements MessageAttachmentRepository {

    private final MessageAttachmentJpaRepository jpaRepository;

    public MessageAttachmentRepositoryImpl(MessageAttachmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public MessageAttachment save(MessageAttachment attachment) {
        MessageAttachmentEntity saved = jpaRepository.save(MessageAttachmentMapper.toEntity(attachment));
        return MessageAttachmentMapper.toDomain(saved);
    }

    @Override
    public List<MessageAttachment> findByMessageId(Long messageId) {
        return jpaRepository.findByMessageId(messageId)
                .stream()
                .map(MessageAttachmentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<MessageAttachment> findByFileKey(String fileKey) {
        return jpaRepository.findByFileKey(fileKey).map(MessageAttachmentMapper::toDomain);
    }
}
