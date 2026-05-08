package com.tjtest.backend.infrastructure.mapper;

import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.infrastructure.persistence.solicitation.SolicitationEntity;

public class SolicitationMapper {
    
    public static Solicitation toDomain(SolicitationEntity entity) {
        return Solicitation.restore(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getApplicant(), entity.getAssigned(), entity.getDate(), entity.getStatus());
    }

    public static SolicitationEntity toEntity(Solicitation solicitation) {
        SolicitationEntity entity =  new SolicitationEntity();
        entity.setId(solicitation.getId());
        entity.setTitle(solicitation.getTitle());
        entity.setDescription(solicitation.getDescription());
        entity.setApplicant(solicitation.getApplicant());
        entity.setAssigned(solicitation.getAssigned());
        entity.setDate(solicitation.getDate());
        entity.setStatus(solicitation.getStatus());
        return entity;
    }
}
