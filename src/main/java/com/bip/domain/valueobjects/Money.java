package com.bip.domain.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    
    private final BigDecimal value;
    
    public static final Money ZERO = new Money(BigDecimal.ZERO);
    
    public Money(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("Valor monetário não pode ser nulo");
        }
        this.value = value.setScale(2, RoundingMode.HALF_UP);
    }
    
    public Money(double value) {
        this(BigDecimal.valueOf(value));
    }
    
    public Money(String value) {
        this(new BigDecimal(value));
    }
    
    public Money add(Money other) {
        if (other == null) {
            throw new IllegalArgumentException("Valor para soma não pode ser nulo");
        }
        return new Money(this.value.add(other.value));
    }
    
    public Money subtract(Money other) {
        if (other == null) {
            throw new IllegalArgumentException("Valor para subtração não pode ser nulo");
        }
        return new Money(this.value.subtract(other.value));
    }
    
    public Money multiply(BigDecimal multiplier) {
        if (multiplier == null) {
            throw new IllegalArgumentException("Multiplicador não pode ser nulo");
        }
        return new Money(this.value.multiply(multiplier));
    }
    
    public Money divide(BigDecimal divisor) {
        if (divisor == null || divisor.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Divisor não pode ser nulo ou zero");
        }
        return new Money(this.value.divide(divisor, 2, RoundingMode.HALF_UP));
    }
    
    public boolean isZero() {
        return value.compareTo(BigDecimal.ZERO) == 0;
    }
    
    public boolean isPositive() {
        return value.compareTo(BigDecimal.ZERO) > 0;
    }
    
    public boolean isNegative() {
        return value.compareTo(BigDecimal.ZERO) < 0;
    }
    
    public boolean isNegativeOrZero() {
        return value.compareTo(BigDecimal.ZERO) <= 0;
    }
    
    public boolean isGreaterThan(Money other) {
        if (other == null) return true;
        return this.value.compareTo(other.value) > 0;
    }
    
    public boolean isGreaterOrEqualThan(Money other) {
        if (other == null) return true;
        return this.value.compareTo(other.value) >= 0;
    }
    
    public boolean isLessThan(Money other) {
        if (other == null) return false;
        return this.value.compareTo(other.value) < 0;
    }
    
    public boolean isLessOrEqualThan(Money other) {
        if (other == null) return false;
        return this.value.compareTo(other.value) <= 0;
    }
    
    public BigDecimal getValue() {
        return value;
    }
    
    public double getDoubleValue() {
        return value.doubleValue();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Money money = (Money) obj;
        return Objects.equals(value, money.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return String.format("R$ %.2f", value.doubleValue());
    }
}