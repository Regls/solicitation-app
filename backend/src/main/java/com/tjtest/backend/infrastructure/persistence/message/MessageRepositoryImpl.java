package com.tjtest.backend.infrastructure.persistence.message;

import com.tjtest.backend.domain.Message;
import com.tjtest.backend.domain.MessageRepository;
import com.tjtest.backend.infrastructure.mapper.MessageMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class MessageRepositoryImpl implements MessageRepository {

    private final MessageJpaRepository jpaRepository;

    public MessageRepositoryImpl(MessageJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Message save(Message message) {
        MessageEntity saved = jpaRepository.save(MessageMapper.toEntity(message));
        return MessageMapper.toDomain(saved);
    }

    @Override
    public List<Message> findBySolicitationId(Long solicitationId) {
        return jpaRepository.findBySolicitationIdOrderBySentAtAsc(solicitationId)
                .stream()
                .map(MessageMapper::toDomain)
                .collect(Collectors.toList());
    }
}
