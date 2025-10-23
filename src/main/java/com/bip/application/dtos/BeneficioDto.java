package com.bip.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BeneficioDto {
    
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal valor;
    private boolean ativo;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
    private Long versao;
    
    public BeneficioDto() {}
    
    public BeneficioDto(Long id, String nome, String descricao, BigDecimal valor, 
                       boolean ativo, LocalDateTime criadoEm, LocalDateTime atualizadoEm, Long versao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.ativo = ativo;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
        this.versao = versao;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }
    
    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    public void setAtualizadoEm(LocalDateTime atualizadoEm) { this.atualizadoEm = atualizadoEm; }
    
    public Long getVersao() { return versao; }
    public void setVersao(Long versao) { this.versao = versao; }
}