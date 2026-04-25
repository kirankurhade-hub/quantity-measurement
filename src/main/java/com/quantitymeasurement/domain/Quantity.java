package com.quantitymeasurement.domain;

import com.quantitymeasurement.domain.unit.IMeasurable;
import com.quantitymeasurement.exception.QuantityException;

import java.util.Objects;

/**
 * Generic, immutable value object representing a measurement in any unit category.
 * <p>
 * The type parameter {@code U} is bounded by {@link IMeasurable} so that
 * one class handles LENGTH, WEIGHT, VOLUME, TEMPERATURE without duplication (DRY).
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

    /**
     * Two quantities are equal when they represent the same physical magnitude,
     * compared in the base unit within floating-point tolerance.
     */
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
