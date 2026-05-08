package com.tjtest.backend.interfaces.controller;

import com.tjtest.backend.application.message.DownloadAttachmentUseCase;
import com.tjtest.backend.application.message.MessageQueryService;
import com.tjtest.backend.application.message.SendMessageUseCase;
import com.tjtest.backend.domain.Message;
import com.tjtest.backend.domain.MessageAttachment;
import com.tjtest.backend.interfaces.dto.AttachmentResponse;
import com.tjtest.backend.interfaces.dto.MessageResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/solicitations/{solicitationId}/messages")
public class MessageController {

    private final SendMessageUseCase sendMessageUseCase;
    private final MessageQueryService messageQueryService;
    private final DownloadAttachmentUseCase downloadAttachmentUseCase;

    public MessageController(SendMessageUseCase sendMessageUseCase, MessageQueryService messageQueryService, DownloadAttachmentUseCase downloadAttachmentUseCase) {
        this.sendMessageUseCase = sendMessageUseCase;
        this.messageQueryService = messageQueryService;
        this.downloadAttachmentUseCase = downloadAttachmentUseCase;
    }

    @GetMapping
    public List<MessageResponse> findAll(@PathVariable Long solicitationId, @AuthenticationPrincipal Jwt jwt) {
        String requesterId = jwt.getSubject();
        String requesterUsername = jwt.getClaim("preferred_username");
        String requesterEmail = jwt.getClaim("email");

        return messageQueryService.findBySolicitationId(solicitationId, requesterId, requesterUsername, requesterEmail)
                .stream()
                .map(msg -> {
                    List<AttachmentResponse> attachments = messageQueryService.findAttachmentsByMessageId(msg.getId())
                            .stream().map(AttachmentResponse::fromDomain).toList();
                    return MessageResponse.fromDomain(msg, attachments);
                })
                .toList();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public MessageResponse send(
            @PathVariable Long solicitationId,
            @RequestPart(required = false) String content,
            @RequestPart(required = false) MultipartFile file,
            @AuthenticationPrincipal Jwt jwt) {

        String senderId = jwt.getSubject();
        String senderUsername = jwt.getClaim("preferred_username");
        String senderEmail = jwt.getClaim("email");

        Message saved = sendMessageUseCase.execute(solicitationId, senderId, senderUsername, senderEmail, content, file);
        List<AttachmentResponse> attachments = messageQueryService.findAttachmentsByMessageId(saved.getId())
                .stream().map(AttachmentResponse::fromDomain).toList();
        return MessageResponse.fromDomain(saved, attachments);
    }

    @GetMapping("/attachments/{fileKey}")
    public ResponseEntity<byte[]> download(@PathVariable Long solicitationId, @PathVariable String fileKey) {
        MessageAttachment attachment = downloadAttachmentUseCase.findByFileKey(fileKey);
        byte[] data = downloadAttachmentUseCase.loadFile(fileKey);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + attachment.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(attachment.getFileType()))
                .body(data);
    }
}
