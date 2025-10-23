package com.bip.application.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class TransferenciaDto {
    
    @NotNull(message = "ID do benefício de origem é obrigatório")
    private Long beneficioOrigemId;
    
    @NotNull(message = "ID do benefício de destino é obrigatório")
    private Long beneficioDestinoId;
    
    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal valor;
    
    private String descricao;
    
    public TransferenciaDto() {}
    
    public TransferenciaDto(Long beneficioOrigemId, Long beneficioDestinoId, 
                           BigDecimal valor, String descricao) {
        this.beneficioOrigemId = beneficioOrigemId;
        this.beneficioDestinoId = beneficioDestinoId;
        this.valor = valor;
        this.descricao = descricao;
    }
    
    public Long getBeneficioOrigemId() { return beneficioOrigemId; }
    public void setBeneficioOrigemId(Long beneficioOrigemId) { this.beneficioOrigemId = beneficioOrigemId; }
    
    public Long getBeneficioDestinoId() { return beneficioDestinoId; }
    public void setBeneficioDestinoId(Long beneficioDestinoId) { this.beneficioDestinoId = beneficioDestinoId; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}