package com.quantitymeasurement.exception;

/**
 * Thrown when an invalid quantity operation is attempted —
 * e.g. null unit, category mismatch, or division by zero.
 */
public class QuantityException extends RuntimeException {

    public QuantityException(String message) {
        super(message);
    }
}
