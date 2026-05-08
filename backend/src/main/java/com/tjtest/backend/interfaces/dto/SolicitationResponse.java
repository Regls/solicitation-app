package com.tjtest.backend.interfaces.dto;

import com.tjtest.backend.domain.Solicitation;

import static com.tjtest.backend.interfaces.dto.utils.FormatUtils.formatDateTime;

public record SolicitationResponse (
    Long id,
    String title,
    String description,
    String applicant,
    String assigned,
    String date,
    String status
) {
    public static SolicitationResponse fromDomain(Solicitation solicitation) {
        return new SolicitationResponse(
            solicitation.getId(),
            solicitation.getTitle(),
            solicitation.getDescription(),
            solicitation.getApplicant(),
            solicitation.getAssigned(),
            formatDateTime(solicitation.getDate()),
            solicitation.getStatus().name());
    }
}
