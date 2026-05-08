package com.tjtest.backend.application.solicitation;

import org.springframework.stereotype.Service;

import com.tjtest.backend.application.mail.SolicitationMailService;
import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;

@Service
public class AnalyzeSolicitationUseCase {
    
    private final SolicitationRepository solicitationRepository;
    private final SolicitationMailService mailService;

    public AnalyzeSolicitationUseCase(SolicitationRepository solicitationRepository, SolicitationMailService mailService) {
        this.solicitationRepository = solicitationRepository;
        this.mailService = mailService;
    }

    public void execute(Long solicitationId) {
        Solicitation solicitation = solicitationRepository.findById(solicitationId)
                .orElseThrow();
        
        solicitation.analyze();
        solicitationRepository.save(solicitation);
        mailService.sendStatusUpdate(solicitation);
    }
}
