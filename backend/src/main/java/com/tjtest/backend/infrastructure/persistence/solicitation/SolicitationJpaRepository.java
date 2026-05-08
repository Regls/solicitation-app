package com.tjtest.backend.infrastructure.persistence.solicitation;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitationJpaRepository extends JpaRepository<SolicitationEntity, Long> {

    List<SolicitationEntity> findByApplicant(String applicant);
}
