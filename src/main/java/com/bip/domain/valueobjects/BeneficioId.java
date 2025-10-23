package com.bip.domain.valueobjects;

import java.util.Objects;

public class BeneficioId {
    
    private final Long value;
    
    public BeneficioId(Long value) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("ID do benefício deve ser um número positivo");
        }
        this.value = value;
    }
    
    public Long getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BeneficioId that = (BeneficioId) obj;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return String.valueOf(value);
    }
}