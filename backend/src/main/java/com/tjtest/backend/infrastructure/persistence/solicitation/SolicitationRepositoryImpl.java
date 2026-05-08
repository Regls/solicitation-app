package com.tjtest.backend.infrastructure.persistence.solicitation;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import com.tjtest.backend.domain.Solicitation;
import com.tjtest.backend.domain.SolicitationRepository;
import com.tjtest.backend.infrastructure.mapper.SolicitationMapper;

import java.util.stream.Collectors;

@Repository
public class SolicitationRepositoryImpl implements SolicitationRepository {
    
    private final SolicitationJpaRepository jpaRepository;

    public SolicitationRepositoryImpl(SolicitationJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Solicitation> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(SolicitationMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Solicitation> findByApplicant(String applicant) {
        return jpaRepository.findByApplicant(applicant)
                .stream()
                .map(SolicitationMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Solicitation> findById(Long id) {
        return jpaRepository.findById(id)
                .map(SolicitationMapper::toDomain);
    }

    @Override
    public Solicitation save(Solicitation solicitation) {
        SolicitationEntity entity = SolicitationMapper.toEntity(solicitation);
        SolicitationEntity saved = jpaRepository.save(entity);
        return SolicitationMapper.toDomain(saved);
    }
}
