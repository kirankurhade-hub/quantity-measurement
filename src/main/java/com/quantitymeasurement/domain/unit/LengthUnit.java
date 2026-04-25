package com.quantitymeasurement.domain.unit;

/**
 * Supported length units. Each constant stores a conversion factor to inches
 * (the base unit) enabling cross-unit equality and arithmetic.
 * <p>
 * Implements {@link IMeasurable} so the generic {@code Quantity<LengthUnit>}
 * can be used without any length-specific logic in {@code Quantity} itself.
 */
public enum LengthUnit implements IMeasurable {

    INCH(1.0),
    FEET(12.0);

    private final double inchFactor;

    LengthUnit(double inchFactor) {
        this.inchFactor = inchFactor;
    }

    @Override
    public double toBase(double value) {
        return value * inchFactor;
    }

    @Override
    public double fromBase(double baseValue) {
        return baseValue / inchFactor;
    }

    @Override
    public String getCategory() {
        return "LENGTH";
    }
}
