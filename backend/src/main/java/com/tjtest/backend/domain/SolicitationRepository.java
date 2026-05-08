package com.tjtest.backend.domain;

import java.util.List;
import java.util.Optional;

public interface SolicitationRepository {
    
    List<Solicitation> findAll();

    List<Solicitation> findByApplicant(String applicant);

    Optional<Solicitation> findById(Long id);

    Solicitation save(Solicitation solicitation);
}
