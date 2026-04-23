package com.quantitymeasurement.domain;

import com.quantitymeasurement.domain.unit.LengthUnit;
import com.quantitymeasurement.exception.QuantityException;

import java.util.Objects;

/**
 * Immutable value object representing a length measurement.
 * Two Quantity instances are equal when they represent the same physical
 * magnitude regardless of unit (e.g. 1 foot == 12 inches).
 */
public class Quantity {

    private static final double EPSILON = 0.001;

    private final double value;
    private final LengthUnit unit;

    public Quantity(double value, LengthUnit unit) {
        if (unit == null) throw new QuantityException("Unit cannot be null");
        this.value = value;
        this.unit  = unit;
    }

    public double getValue()    { return value; }
    public LengthUnit getUnit() { return unit; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Quantity other)) return false;
        return Math.abs(unit.toInches(value) - other.unit.toInches(other.value)) < EPSILON;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Math.round(unit.toInches(value) / EPSILON));
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }
}
