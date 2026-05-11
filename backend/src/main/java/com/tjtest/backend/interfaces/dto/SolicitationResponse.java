package com.tjtest.backend.interfaces.dto;

import com.tjtest.backend.domain.Solicitation;

import static com.tjtest.backend.interfaces.dto.utils.FormatUtils.formatDateTime;

public record SolicitationResponse (
    Long id,
    String title,
    String description,
    String applicant,
    String assignedName,
    String assignedOab,
    String date,
    String status
) {
    public static SolicitationResponse fromDomain(Solicitation solicitation) {
        String raw = solicitation.getAssigned();
        String assignedName = null;
        String assignedOab = null;
        if (raw != null) {
            String[] parts = raw.split(" : ", 2);
            assignedName = parts[0];
            assignedOab = parts.length > 1 ? parts[1] : null;
        }
        return new SolicitationResponse(
            solicitation.getId(),
            solicitation.getTitle(),
            solicitation.getDescription(),
            solicitation.getApplicant(),
            assignedName,
            assignedOab,
            formatDateTime(solicitation.getDate()),
            solicitation.getStatus().name());
    }
}
