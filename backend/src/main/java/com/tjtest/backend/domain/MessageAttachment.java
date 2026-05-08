package com.tjtest.backend.domain;

public class MessageAttachment {

    private final Long id;
    private final Long messageId;
    private final String fileName;
    private final String fileKey;
    private final String fileType;

    public MessageAttachment(Long id, Long messageId, String fileName, String fileKey, String fileType) {
        this.id = id;
        this.messageId = messageId;
        this.fileName = fileName;
        this.fileKey = fileKey;
        this.fileType = fileType;
    }

    public static MessageAttachment create(Long messageId, String fileName, String fileKey, String fileType) {
        return new MessageAttachment(null, messageId, fileName, fileKey, fileType);
    }

    public Long getId() { return id; }
    public Long getMessageId() { return messageId; }
    public String getFileName() { return fileName; }
    public String getFileKey() { return fileKey; }
    public String getFileType() { return fileType; }
}
