package com.quantitymeasurement;

import com.quantitymeasurement.domain.Quantity;
import com.quantitymeasurement.domain.unit.LengthUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UC3 - Generic Quantity Class for DRY Principle
 * Concepts: DRY, Polymorphism, ENUM Usage, Abstraction, equals Override,
 *           Single Responsibility Principle, Scalability, Refactoring Best Practices
 */
@DisplayName("UC3 - Generic Quantity Class (DRY Principle)")
class UC3_GenericQuantityTest {

    @Test
    @DisplayName("Generic Quantity<LengthUnit> equals works correctly")
    void genericQuantity_equalityByBaseUnit() {
        Quantity<LengthUnit> a = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(12.0, LengthUnit.INCH);
        assertEquals(a, b);
    }

    @Test
    @DisplayName("One Quantity class handles all unit types - same class name")
    void sameClassForAllCategories() {
        Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals("com.quantitymeasurement.domain.Quantity", length.getClass().getName());
    }

    @Test
    @DisplayName("LengthUnit implements IMeasurable - toBase and fromBase work")
    void lengthUnit_implementsIMeasurable() {
        assertEquals(12.0, LengthUnit.FEET.toBase(1.0), 0.001);
        assertEquals(1.0, LengthUnit.FEET.fromBase(12.0), 0.001);
        assertEquals("LENGTH", LengthUnit.FEET.getCategory());
    }

    @Test
    @DisplayName("Category mismatch prevents incorrect equality")
    void differentCategoryQuantities_areNeverEqual() {
        Quantity<LengthUnit> a = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(1.0, LengthUnit.INCH);
        assertNotEquals(a, b);
    }
}
