package com.tjtest.backend.infrastructure.persistence.message;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageJpaRepository extends JpaRepository<MessageEntity, Long> {
    List<MessageEntity> findBySolicitationIdOrderBySentAtAsc(Long solicitationId);
}
