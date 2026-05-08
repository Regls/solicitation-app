package com.tjtest.backend.interfaces.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.tjtest.backend.interfaces.dto.CreateSolicitationRequest;
import com.tjtest.backend.interfaces.dto.SolicitationResponse;
import com.tjtest.backend.application.solicitation.AnalyzeSolicitationUseCase;
import com.tjtest.backend.application.solicitation.AssignSolicitationUseCase;
import com.tjtest.backend.application.solicitation.CreateSolicitationUseCase;
import com.tjtest.backend.application.solicitation.DoneSolicitationUseCase;
import com.tjtest.backend.application.solicitation.SolicitationQueryService;
import com.tjtest.backend.domain.Solicitation;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/api/solicitations")
public class SolicitationController {
    
    private final SolicitationQueryService solicitationQueryService;
    private final CreateSolicitationUseCase createSolicitationUseCase;
    private final AnalyzeSolicitationUseCase analyzeSolicitationUseCase;
    private final DoneSolicitationUseCase doneSolicitationUseCase;
    private final AssignSolicitationUseCase assignSolicitationUseCase;

    public SolicitationController(
        SolicitationQueryService solicitationQueryService,
        CreateSolicitationUseCase createSolicitationUseCase,
        AnalyzeSolicitationUseCase analyzeSolicitationUseCase,
        DoneSolicitationUseCase doneSolicitationUseCase,
        AssignSolicitationUseCase assignSolicitationUseCase
    ) {
        this.solicitationQueryService = solicitationQueryService;
        this.createSolicitationUseCase = createSolicitationUseCase;
        this.analyzeSolicitationUseCase = analyzeSolicitationUseCase;
        this.doneSolicitationUseCase = doneSolicitationUseCase;
        this.assignSolicitationUseCase = assignSolicitationUseCase;
    }

    @GetMapping
    public List<SolicitationResponse> findAll() {
        return solicitationQueryService.findAll().stream()
                .map(SolicitationResponse::fromDomain)
                .toList();
    }

    @GetMapping("/me")
    public List<SolicitationResponse> findMine(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaim("email");
        return solicitationQueryService.findByApplicant(email).stream()
                .map(SolicitationResponse::fromDomain)
                .toList();
    }

    @GetMapping("/{id}")
    public SolicitationResponse findById(@PathVariable Long id) {
        Solicitation solicitation = solicitationQueryService.findById(id);
        return SolicitationResponse.fromDomain(solicitation);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SolicitationResponse create(@RequestBody CreateSolicitationRequest request, @AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaim("email");
        Solicitation solicitation = createSolicitationUseCase.execute(request.title(), request.description(), email);
        return SolicitationResponse.fromDomain(solicitation);
    }

    @PutMapping("/{id}/assign")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void assign(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        String keycloakId = jwt.getSubject();
        String username = jwt.getClaim("preferred_username");
        assignSolicitationUseCase.execute(id, keycloakId, username);
    }

    @PutMapping("/{id}/analyze")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void analyze(@PathVariable Long id) {
        analyzeSolicitationUseCase.execute(id);
    }

    @PutMapping("/{id}/done")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void done(@PathVariable Long id) {
        doneSolicitationUseCase.execute(id);
    }
}
