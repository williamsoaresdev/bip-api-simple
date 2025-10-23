package com.bip.application.usecases;

import com.bip.application.dtos.TransferenciaDto;
import com.bip.domain.entities.Beneficio;
import com.bip.domain.repositories.BeneficioRepository;
import com.bip.domain.services.TransferenciaService;
import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class TransferenciaUseCase {
    
    private final BeneficioRepository beneficioRepository;
    private final TransferenciaService transferenciaService;
    
    public TransferenciaUseCase(BeneficioRepository beneficioRepository, 
                               TransferenciaService transferenciaService) {
        this.beneficioRepository = beneficioRepository;
        this.transferenciaService = transferenciaService;
    }
    
    public TransferenciaService.TransferenciaResultado executarTransferencia(TransferenciaDto dto) {
        
        validarDadosTransferencia(dto);
        
        BeneficioId origemId = new BeneficioId(dto.getBeneficioOrigemId());
        BeneficioId destinoId = new BeneficioId(dto.getBeneficioDestinoId());
        
        List<BeneficioId> idsOrdenados = Arrays.asList(origemId, destinoId);
        idsOrdenados.sort((a, b) -> a.getValue().compareTo(b.getValue()));
        
        List<Beneficio> beneficios = beneficioRepository.findByIdsWithLock(idsOrdenados);
        
        if (beneficios.size() != 2) {
            throw new IllegalArgumentException("Um ou ambos benefícios não foram encontrados");
        }
        
        Beneficio origem = beneficios.stream()
            .filter(b -> b.getId().equals(origemId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Benefício de origem não encontrado"));
            
        Beneficio destino = beneficios.stream()
            .filter(b -> b.getId().equals(destinoId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Benefício de destino não encontrado"));
        
        Money valor = new Money(dto.getValor());
        TransferenciaService.TransferenciaResultado resultado = 
            transferenciaService.executarTransferencia(origem, destino, valor, dto.getDescricao());
        
        if (resultado.isSucesso()) {
            beneficioRepository.save(origem);
            beneficioRepository.save(destino);
        }
        
        return resultado;
    }
    
    private void validarDadosTransferencia(TransferenciaDto dto) {
        if (dto.getBeneficioOrigemId().equals(dto.getBeneficioDestinoId())) {
            throw new IllegalArgumentException("Benefícios de origem e destino devem ser diferentes");
        }
        if (dto.getValor().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor da transferência deve ser positivo");
        }
    }
}