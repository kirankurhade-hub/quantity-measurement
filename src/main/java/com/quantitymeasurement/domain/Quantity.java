package com.quantitymeasurement.domain;

import com.quantitymeasurement.domain.unit.IMeasurable;
import com.quantitymeasurement.exception.QuantityException;

import java.util.Objects;

/**
 * Generic, immutable value object representing a measurement in any unit category.
 * UC5: convertTo() — unit-to-unit conversion.
 * UC6: add() — addition of two quantities normalised through the base unit.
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

    // ── UC5: Conversion ───────────────────────────────────────────────────────

    public Quantity<U> convertTo(U targetUnit) {
        validateSameCategory(targetUnit);
        return new Quantity<>(targetUnit.fromBase(unit.toBase(value)), targetUnit);
    }

    // ── UC6: Addition ─────────────────────────────────────────────────────────

    /**
     * Adds two quantities by normalising both to the base unit and expressing
     * the result in this quantity's unit.
     */
    public Quantity<U> add(Quantity<U> other) {
        validateSameCategory(other.unit);
        double resultBase = unit.toBase(value) + other.unit.toBase(other.value);
        return new Quantity<>(unit.fromBase(resultBase), unit);
    }

    // ── Validation ────────────────────────────────────────────────────────────

    private void validateSameCategory(IMeasurable other) {
        if (!unit.getCategory().equals(other.getCategory()))
            throw new QuantityException(
                "Category mismatch: " + unit.getCategory() + " vs " + other.getCategory());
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
