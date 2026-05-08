package com.tjtest.backend.domain;

import java.util.List;

public interface MessageRepository {
    Message save(Message message);
    List<Message> findBySolicitationId(Long solicitationId);
}
