package com.tjtest.backend.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MessageAttachmentJpaRepository extends JpaRepository<MessageAttachmentEntity, Long> {
    List<MessageAttachmentEntity> findByMessageId(Long messageId);
    Optional<MessageAttachmentEntity> findByFileKey(String fileKey);
}
