package com.tjtest.backend.infrastructure.persistence.solicitation;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import com.tjtest.backend.domain.SolicitationStatus;

@Entity
@Table(name = "solicitations")
public class SolicitationEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String applicant;

    @Column
    private String assigned;

    @Column(nullable = false)
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SolicitationStatus status;

    public SolicitationEntity() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getApplicant() { return applicant; }
    public String getAssigned() { return assigned; }
    public LocalDateTime getDate() { return date; }
    public SolicitationStatus getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setApplicant(String applicant) { this.applicant = applicant; }
    public void setAssigned(String assigned) { this.assigned = assigned; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setStatus(SolicitationStatus status) { this.status = status; }

}
