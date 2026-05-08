package com.tjtest.backend.application.solicitation;

import org.springframework.stereotype.Service;

import com.tjtest.backend.application.mail.SolicitationMailService;
import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;
import com.tjtest.backend.domain.User;
import com.tjtest.backend.domain.UserRepository;
import com.tjtest.backend.exception.ResourceNotFoundException;

@Service
public class AssignSolicitationUseCase {

    private final SolicitationRepository solicitationRepository;
    private final SolicitationMailService mailService;
    private final UserRepository userRepository;

    public AssignSolicitationUseCase(SolicitationRepository solicitationRepository, SolicitationMailService mailService, UserRepository userRepository) {
        this.solicitationRepository = solicitationRepository;
        this.mailService = mailService;
        this.userRepository = userRepository;
    }

    public void execute(Long solicitationId, String keycloakId, String username) {
        Solicitation solicitation = solicitationRepository.findById(solicitationId)
                .orElseThrow(() -> new ResourceNotFoundException("Solicitation not found"));

        User user = userRepository.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String display = user.getOabNumber() != null
                ? username + " : " + user.getOabNumber()
                : username;

        solicitation.assign(display);
        solicitationRepository.save(solicitation);
        mailService.sendStatusUpdate(solicitation);
    }
}
