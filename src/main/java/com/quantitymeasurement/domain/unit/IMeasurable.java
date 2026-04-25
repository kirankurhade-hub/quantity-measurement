package com.quantitymeasurement.domain.unit;

/**
 * Contract for all unit enums in any measurement category.
 * Each enum constant must know how to convert its values to and from
 * the category's canonical base unit.
 */
public interface IMeasurable {

    /** Converts a value expressed in this unit to the category base unit. */
    double toBase(double value);

    /** Converts a base-unit value back to this unit. */
    double fromBase(double baseValue);

    /** Returns the measurement category name (e.g. "LENGTH"). */
    String getCategory();
}
