package com.tjtest.backend.application.solicitation;

import org.springframework.stereotype.Service;

import com.tjtest.backend.application.mail.SolicitationMailService;
import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;

@Service
public class CreateSolicitationUseCase {
    
    private final SolicitationRepository solicitationRepository;
    private final SolicitationMailService mailService;

    public CreateSolicitationUseCase(SolicitationRepository solicitationRepository, SolicitationMailService mailService) {
        this.solicitationRepository = solicitationRepository;
        this.mailService = mailService;
    }

    public Solicitation execute(String title, String description, String applicant) {
        Solicitation solicitation = Solicitation.create(title, description, applicant);
        Solicitation saved = solicitationRepository.save(solicitation);
        mailService.sendStatusUpdate(saved);
        return saved;
    }
}
