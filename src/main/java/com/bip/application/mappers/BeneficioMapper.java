package com.bip.application.mappers;

import com.bip.application.dtos.BeneficioDto;
import com.bip.application.dtos.CriarBeneficioDto;
import com.bip.domain.entities.Beneficio;
import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;
import org.springframework.stereotype.Component;

@Component
public class BeneficioMapper {
    
    public static BeneficioDto toDto(Beneficio beneficio) {
        if (beneficio == null) return null;
        
        return new BeneficioDto(
            beneficio.getId() != null ? beneficio.getId().getValue() : null,
            beneficio.getNome(),
            beneficio.getDescricao(),
            beneficio.getValor().getValue(),
            beneficio.isAtivo(),
            beneficio.getCriadoEm(),
            beneficio.getAtualizadoEm(),
            beneficio.getVersao()
        );
    }
    
    public static Beneficio toEntity(BeneficioDto dto) {
        if (dto == null) return null;
        
        BeneficioId id = dto.getId() != null ? new BeneficioId(dto.getId()) : null;
        Money valor = new Money(dto.getValor());
        
        return new Beneficio(
            id,
            dto.getNome(),
            dto.getDescricao(),
            valor,
            dto.isAtivo(),
            dto.getCriadoEm(),
            dto.getAtualizadoEm(),
            dto.getVersao()
        );
    }
    
    public static Beneficio toEntityFromCreateDto(CriarBeneficioDto dto) {
        if (dto == null) return null;
        
        Money valor = new Money(dto.getValor());
        Beneficio beneficio = new Beneficio(dto.getNome(), dto.getDescricao(), valor);
        
        if (dto.getAtivo() != null && !dto.getAtivo()) {
            beneficio.desativar();
        }
        
        return beneficio;
    }
}