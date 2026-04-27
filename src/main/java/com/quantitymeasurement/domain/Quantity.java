package com.quantitymeasurement.domain;

import com.quantitymeasurement.domain.unit.IMeasurable;
import com.quantitymeasurement.exception.QuantityException;

import java.util.Objects;

/**
 * Generic, immutable value object representing a measurement in any unit category.
 * UC5: Added {@link #convertTo(IMeasurable)} for unit-to-unit conversion.
 *
 * @param <U> the unit enum type (must implement {@link IMeasurable})
 */
public class Quantity<U extends IMeasurable> {

    private static final double EPSILON = 0.001;

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (unit == null) throw new QuantityException("Unit cannot be null");
        this.value = value;
        this.unit  = unit;
    }

    public double getValue() { return value; }
    public U getUnit()       { return unit; }

    // ── UC5: Unit-to-unit conversion ─────────────────────────────────────────

    /**
     * Returns a new Quantity with the same physical magnitude expressed in targetUnit.
     * The original instance is never mutated (immutability).
     */
    public Quantity<U> convertTo(U targetUnit) {
        if (!unit.getCategory().equals(targetUnit.getCategory()))
            throw new QuantityException("Cannot convert between different categories");
        double baseValue = unit.toBase(value);
        return new Quantity<>(targetUnit.fromBase(baseValue), targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Quantity<?> other)) return false;
        if (!unit.getCategory().equals(other.unit.getCategory())) return false;
        return Math.abs(unit.toBase(value) - other.unit.toBase(other.value)) < EPSILON;
    }

    @Override
    public int hashCode() {
        long rounded = Math.round(unit.toBase(value) / EPSILON);
        return Objects.hash(unit.getCategory(), rounded);
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }
}
