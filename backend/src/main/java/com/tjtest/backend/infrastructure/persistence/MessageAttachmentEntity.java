package com.tjtest.backend.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "message_attachments")
public class MessageAttachmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_id", nullable = false)
    private Long messageId;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_key", nullable = false, unique = true)
    private String fileKey;

    @Column(name = "file_type", nullable = false)
    private String fileType;

    public MessageAttachmentEntity() {}

    public Long getId() { return id; }
    public Long getMessageId() { return messageId; }
    public String getFileName() { return fileName; }
    public String getFileKey() { return fileKey; }
    public String getFileType() { return fileType; }

    public void setId(Long id) { this.id = id; }
    public void setMessageId(Long messageId) { this.messageId = messageId; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFileKey(String fileKey) { this.fileKey = fileKey; }
    public void setFileType(String fileType) { this.fileType = fileType; }
}
