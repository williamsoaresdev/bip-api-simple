package com.bip.domain.entities;

import com.bip.domain.valueobjects.BeneficioId;
import com.bip.domain.valueobjects.Money;

import java.time.LocalDateTime;

public class Beneficio {
    
    private BeneficioId id;
    private String nome;
    private String descricao;
    private Money valor;
    private boolean ativo;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
    private Long versao;
    
    public Beneficio(String nome, String descricao, Money valor) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (valor == null || valor.isNegative()) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        
        this.nome = nome.trim();
        this.descricao = descricao != null ? descricao.trim() : "";
        this.valor = valor;
        this.ativo = true;
        this.criadoEm = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
        this.versao = 0L;
    }
    
    public Beneficio(BeneficioId id, String nome, String descricao, Money valor, 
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
    
    public boolean possuiSaldoSuficiente(Money valor) {
        return this.valor.isGreaterOrEqualThan(valor);
    }
    
    public void debitar(Money valor) {
        if (!ativo) {
            throw new IllegalStateException("Não é possível debitar de benefício inativo: " + nome);
        }
        if (!possuiSaldoSuficiente(valor)) {
            throw new IllegalArgumentException(
                String.format("Saldo insuficiente no benefício '%s'. Saldo atual: %s, Valor solicitado: %s",
                    nome, this.valor, valor));
        }
        this.valor = this.valor.subtract(valor);
        this.atualizadoEm = LocalDateTime.now();
    }
    
    public void creditar(Money valor) {
        if (!ativo) {
            throw new IllegalStateException("Não é possível creditar em benefício inativo: " + nome);
        }
        if (valor.isNegativeOrZero()) {
            throw new IllegalArgumentException("Valor para crédito deve ser positivo");
        }
        this.valor = this.valor.add(valor);
        this.atualizadoEm = LocalDateTime.now();
    }
    
    public void ativar() {
        if (ativo) {
            throw new IllegalStateException("Benefício já está ativo: " + nome);
        }
        this.ativo = true;
        this.atualizadoEm = LocalDateTime.now();
    }
    
    public void desativar() {
        if (!ativo) {
            throw new IllegalStateException("Benefício já está inativo: " + nome);
        }
        this.ativo = false;
        this.atualizadoEm = LocalDateTime.now();
    }
    
    public void atualizar(String nome, String descricao) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nome = nome.trim();
        this.descricao = descricao != null ? descricao.trim() : "";
        this.atualizadoEm = LocalDateTime.now();
    }
    
    public BeneficioId getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Money getValor() { return valor; }
    public boolean isAtivo() { return ativo; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    public Long getVersao() { return versao; }
    
    public void setId(BeneficioId id) { this.id = id; }
    public void setVersao(Long versao) { this.versao = versao; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Beneficio beneficio = (Beneficio) obj;
        return id != null && id.equals(beneficio.id);
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return String.format("Beneficio{id=%s, nome='%s', valor=%s, ativo=%s}", 
            id, nome, valor, ativo);
    }
}