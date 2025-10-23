package com.bip.infrastructure.repositories;

import com.bip.domain.entities.Beneficio;
import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;

public class BeneficioJpaMapper {
    
    public static BeneficioJpaEntity toJpaEntity(Beneficio beneficio) {
        if (beneficio == null) return null;
        
        BeneficioJpaEntity jpaEntity = new BeneficioJpaEntity();
        
        if (beneficio.getId() != null) {
            jpaEntity.setId(beneficio.getId().getValue());
        }
        
        jpaEntity.setNome(beneficio.getNome());
        jpaEntity.setDescricao(beneficio.getDescricao());
        jpaEntity.setValor(beneficio.getValor().getValue());
        jpaEntity.setAtivo(beneficio.isAtivo());
        jpaEntity.setCriadoEm(beneficio.getCriadoEm());
        jpaEntity.setAtualizadoEm(beneficio.getAtualizadoEm());
        jpaEntity.setVersao(beneficio.getVersao());
        
        return jpaEntity;
    }
    
    public static Beneficio toDomainEntity(BeneficioJpaEntity jpaEntity) {
        if (jpaEntity == null) return null;
        
        BeneficioId id = jpaEntity.getId() != null ? new BeneficioId(jpaEntity.getId()) : null;
        Money valor = new Money(jpaEntity.getValor());
        
        return new Beneficio(
            id,
            jpaEntity.getNome(),
            jpaEntity.getDescricao(),
            valor,
            jpaEntity.getAtivo(),
            jpaEntity.getCriadoEm(),
            jpaEntity.getAtualizadoEm(),
            jpaEntity.getVersao()
        );
    }
}