package com.quantitymeasurement.domain.unit;

/**
 * Supported length units. Each constant stores its conversion factor to inches
 * (the base unit), enabling cross-unit equality and arithmetic.
 * <p>
 * UC4: Extended with YARD and CENTIMETER for broader unit coverage.
 */
public enum LengthUnit implements IMeasurable {

    INCH(1.0),
    FEET(12.0),
    YARD(36.0),
    CENTIMETER(0.393701);   // 1 cm = 0.393701 inches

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
