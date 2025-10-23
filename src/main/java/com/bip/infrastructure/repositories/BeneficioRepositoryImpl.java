package com.bip.infrastructure.repositories;

import com.bip.domain.entities.Beneficio;
import com.bip.domain.repositories.BeneficioRepository;
import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class BeneficioRepositoryImpl implements BeneficioRepository {
    
    private final SpringDataBeneficioRepository springDataRepository;
    
    public BeneficioRepositoryImpl(SpringDataBeneficioRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }
    
    @Override
    public Beneficio save(Beneficio beneficio) {
        BeneficioJpaEntity jpaEntity = BeneficioJpaMapper.toJpaEntity(beneficio);
        BeneficioJpaEntity saved = springDataRepository.save(jpaEntity);
        return BeneficioJpaMapper.toDomainEntity(saved);
    }
    
    @Override
    public Optional<Beneficio> findById(BeneficioId id) {
        return springDataRepository.findById(id.getValue())
            .map(BeneficioJpaMapper::toDomainEntity);
    }
    
    @Override
    public Optional<Beneficio> findByIdWithLock(BeneficioId id) {
        return springDataRepository.findByIdWithLock(id.getValue())
            .map(BeneficioJpaMapper::toDomainEntity);
    }
    
    @Override
    public List<Beneficio> findByIdsWithLock(List<BeneficioId> ids) {
        List<Long> longIds = ids.stream()
            .map(BeneficioId::getValue)
            .collect(Collectors.toList());
            
        return springDataRepository.findByIdsWithLock(longIds)
            .stream()
            .map(BeneficioJpaMapper::toDomainEntity)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Beneficio> findAll() {
        return springDataRepository.findAll()
            .stream()
            .map(BeneficioJpaMapper::toDomainEntity)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Beneficio> findAllActive() {
        return springDataRepository.findAllActive()
            .stream()
            .map(BeneficioJpaMapper::toDomainEntity)
            .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Beneficio> findByNome(String nome) {
        return springDataRepository.findByNomeIgnoreCase(nome)
            .map(BeneficioJpaMapper::toDomainEntity);
    }
    
    @Override
    public boolean existsByNome(String nome) {
        return springDataRepository.existsByNomeIgnoreCase(nome);
    }
    
    @Override
    public Money calculateTotalActiveValue() {
        return new Money(springDataRepository.calculateTotalActiveValue());
    }
    
    @Override
    public void deleteById(BeneficioId id) {
        springDataRepository.deleteById(id.getValue());
    }
    
    @Override
    public long count() {
        return springDataRepository.count();
    }
    
    @Override
    public long countActive() {
        return springDataRepository.countActive();
    }
}