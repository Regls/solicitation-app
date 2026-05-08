package com.tjtest.backend.domain;

import java.util.List;
import java.util.Optional;

public interface MessageAttachmentRepository {
    MessageAttachment save(MessageAttachment attachment);
    List<MessageAttachment> findByMessageId(Long messageId);
    Optional<MessageAttachment> findByFileKey(String fileKey);
}
