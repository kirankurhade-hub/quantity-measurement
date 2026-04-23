package com.quantitymeasurement.domain.unit;

/**
 * Supported length units. Each constant stores a conversion factor to inches
 * (the base unit) enabling cross-unit equality comparisons.
 */
public enum LengthUnit {

    INCH(1.0),
    FEET(12.0);

    private final double inchFactor;

    LengthUnit(double inchFactor) {
        this.inchFactor = inchFactor;
    }

    /** Converts a value in this unit to inches. */
    public double toInches(double value) {
        return value * inchFactor;
    }

    /** Converts an inch value back to this unit. */
    public double fromInches(double inches) {
        return inches / inchFactor;
    }
}
