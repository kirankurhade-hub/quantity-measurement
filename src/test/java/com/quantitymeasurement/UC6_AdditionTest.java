package com.quantitymeasurement;

import com.quantitymeasurement.domain.Quantity;
import com.quantitymeasurement.domain.unit.LengthUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UC6 - Addition of Two Length Units
 * Concepts: Arithmetic Operations on Value Objects, Immutability,
 *           Unit Conversion Reusability, Normalization to Base Unit, Commutativity
 */
@DisplayName("UC6 - Addition of Two Length Units")
class UC6_AdditionTest {

    private static final double DELTA = 0.001;

    @Test
    @DisplayName("2 feet + 2 feet should equal 4 feet")
    void addSameUnit_feetPlusFeet() {
        Quantity<LengthUnit> a = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(2.0, LengthUnit.FEET);
        assertEquals(4.0, a.add(b).getValue(), DELTA);
    }

    @Test
    @DisplayName("1 foot + 12 inches should equal 2 feet")
    void addMixedUnits_footPlusInches() {
        Quantity<LengthUnit> foot   = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCH);
        assertEquals(2.0, foot.add(inches).getValue(), DELTA);
    }

    @Test
    @DisplayName("Addition result unit should match caller's unit")
    void addition_resultUnitMatchesCaller() {
        Quantity<LengthUnit> feet   = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCH);
        assertEquals(LengthUnit.FEET, feet.add(inches).getUnit());
    }

    @Test
    @DisplayName("Commutativity: a + b equals b + a in base unit magnitude")
    void addition_isCommutative() {
        Quantity<LengthUnit> a = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(12.0, LengthUnit.INCH);
        assertEquals(a.add(b), b.add(a));
    }

    @Test
    @DisplayName("Immutability: operands unchanged after addition")
    void addition_doesNotMutateOperands() {
        Quantity<LengthUnit> a = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> b = new Quantity<>(6.0, LengthUnit.INCH);
        a.add(b);
        assertEquals(1.0, a.getValue(), DELTA);
        assertEquals(6.0, b.getValue(), DELTA);
    }
}
