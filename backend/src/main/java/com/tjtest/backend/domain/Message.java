package com.tjtest.backend.domain;

import java.time.LocalDateTime;

public class Message {

    private final Long id;
    private final Long solicitationId;
    private final String senderId;
    private final String senderUsername;
    private final String content;
    private final LocalDateTime sentAt;

    public Message(Long id, Long solicitationId, String senderId, String senderUsername, String content, LocalDateTime sentAt) {
        this.id = id;
        this.solicitationId = solicitationId;
        this.senderId = senderId;
        this.senderUsername = senderUsername;
        this.content = content;
        this.sentAt = sentAt;
    }

    public static Message create(Long solicitationId, String senderId, String senderUsername, String content) {
        return new Message(null, solicitationId, senderId, senderUsername, content, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public Long getSolicitationId() { return solicitationId; }
    public String getSenderId() { return senderId; }
    public String getSenderUsername() { return senderUsername; }
    public String getContent() { return content; }
    public LocalDateTime getSentAt() { return sentAt; }
}
