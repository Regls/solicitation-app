package com.tjtest.backend.application.solicitation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;

import com.tjtest.backend.exception.ResourceNotFoundException;

@Service
public class SolicitationQueryService {
    
    private final SolicitationRepository solicitationRepository;

    public SolicitationQueryService(SolicitationRepository solicitationRepository) {
        this.solicitationRepository = solicitationRepository;
    }

    public List<Solicitation> findAll() {
        return solicitationRepository.findAll();
    }

    public List<Solicitation> findByApplicant(String applicant) {
        return solicitationRepository.findByApplicant(applicant);
    }

    public Solicitation findById(Long id) {
        return solicitationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Solicitation not found"));
    }
}
