package com.bip.domain.repositories;

import com.bip.domain.entities.Beneficio;
import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;

import java.util.List;
import java.util.Optional;

public interface BeneficioRepository {
    
    Beneficio save(Beneficio beneficio);
    
    Optional<Beneficio> findById(BeneficioId id);
    
    Optional<Beneficio> findByIdWithLock(BeneficioId id);
    
    List<Beneficio> findByIdsWithLock(List<BeneficioId> ids);
    
    List<Beneficio> findAll();
    
    List<Beneficio> findAllActive();
    
    Optional<Beneficio> findByNome(String nome);
    
    boolean existsByNome(String nome);
    
    Money calculateTotalActiveValue();
    
    void deleteById(BeneficioId id);
    
    long count();
    
    long countActive();
}