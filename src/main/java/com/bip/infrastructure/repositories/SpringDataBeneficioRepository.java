package com.bip.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface SpringDataBeneficioRepository extends JpaRepository<BeneficioJpaEntity, Long> {
    
    @Query("SELECT b FROM BeneficioJpaEntity b WHERE b.ativo = true ORDER BY b.nome")
    List<BeneficioJpaEntity> findAllActive();
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM BeneficioJpaEntity b WHERE b.id = :id")
    Optional<BeneficioJpaEntity> findByIdWithLock(@Param("id") Long id);
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM BeneficioJpaEntity b WHERE b.id IN :ids ORDER BY b.id")
    List<BeneficioJpaEntity> findByIdsWithLock(@Param("ids") List<Long> ids);
    
    @Query("SELECT b FROM BeneficioJpaEntity b WHERE LOWER(b.nome) = LOWER(:nome)")
    Optional<BeneficioJpaEntity> findByNomeIgnoreCase(@Param("nome") String nome);
    
    boolean existsByNomeIgnoreCase(String nome);
    
    @Query("SELECT COALESCE(SUM(b.valor), 0) FROM BeneficioJpaEntity b WHERE b.ativo = true")
    BigDecimal calculateTotalActiveValue();
    
    @Query("SELECT COUNT(b) FROM BeneficioJpaEntity b WHERE b.ativo = true")
    long countActive();
}