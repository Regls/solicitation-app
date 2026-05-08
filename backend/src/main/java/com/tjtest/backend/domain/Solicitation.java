package com.tjtest.backend.domain;

import java.time.LocalDateTime;

import com.tjtest.backend.exception.BusinessException;

public class Solicitation {
    
    private final Long id;
    private String title;
    private String description;
    private String applicant;
    private String assigned;
    private LocalDateTime date;
    private SolicitationStatus status;

    public Solicitation(Long id, String title, String description, String applicant, String assigned, LocalDateTime date, SolicitationStatus status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.applicant = applicant;
        this.assigned = assigned;
        this.date = date;
        this.status = status;
    }

    public static Solicitation create(String title, String description, String applicant) {
        return new Solicitation(null, title, description, applicant, null, LocalDateTime.now(), SolicitationStatus.OPEN);
    }

    public static Solicitation restore(Long id, String title, String description, String applicant, String assigned, LocalDateTime date, SolicitationStatus status) {
        return new Solicitation(id, title, description, applicant, assigned, date, status);
    }

    public void analyze() {
        if (this.status == SolicitationStatus.DONE) throw new BusinessException("Solicitation is already done");
        if (this.status == SolicitationStatus.IN_ANALYSIS) throw new BusinessException("Solicitation already in analysis");
        this.status = SolicitationStatus.IN_ANALYSIS;
    }

    public void done() {
        if (this.status == SolicitationStatus.DONE) throw new BusinessException("Solicitation is already done");
        this.status = SolicitationStatus.DONE;
    }

    public void assign(String assigned) {
        if (this.status != SolicitationStatus.OPEN) throw new BusinessException("Solicitation is not open");
        this.assigned = assigned;
        this.status = SolicitationStatus.IN_ANALYSIS;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getApplicant() { return applicant; }
    public String getAssigned() { return assigned; }
    public LocalDateTime getDate() { return date; }
    public SolicitationStatus getStatus() { return status; }

}
