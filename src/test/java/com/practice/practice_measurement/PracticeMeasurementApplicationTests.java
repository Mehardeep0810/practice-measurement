package com.practice.practice_measurement;

import com.quantity.measurement.enums.LengthUnit;
import com.quantity.measurement.models.QuantityLength;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PracticeMeasurementApplicationTests {

    // -----------------------------
    // UC1–UC4 TEST CASES (commented)
    // -----------------------------

    /*
    @Test
    void testFeetEquality_SameValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(12.5);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(12.5);
        assertEquals(f1, f2);
    }

    @Test
    void testFeetInEquality_DifferentValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(12.5);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(8.5);
        assertNotEquals(f1, f2);
    }

    @Test
    void testFeetNullable_NullValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(5.0);
        assertFalse(f1.equals(null));
    }

    @Test
    void testFeetTypeMismatch() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(15.0);
        assertFalse(f1.equals("Some String"));
    }

    @Test
    void testFeetSameReference() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(20.0);
        assertTrue(f1.equals(f1));
    }

    // Similar UC2, UC3, UC4 tests for Inches, QuantityLength, Yards, Centimeters...
    */

    // -----------------------------
    // UC5 CONVERSION TEST CASES
    // -----------------------------

    @Test
    void testConversion_FeetToInches() {
        double result = QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCH);
        assertEquals(12.0, result, 1e-6);
    }

    @Test
    void testConversion_InchesToFeet() {
        double result = QuantityLength.convert(24.0, LengthUnit.INCH, LengthUnit.FEET);
        assertEquals(2.0, result, 1e-6);
    }

    @Test
    void testConversion_YardsToInches() {
        double result = QuantityLength.convert(1.0, LengthUnit.YARD, LengthUnit.INCH);
        assertEquals(36.0, result, 1e-6);
    }

    @Test
    void testConversion_InchesToYards() {
        double result = QuantityLength.convert(72.0, LengthUnit.INCH, LengthUnit.YARD);
        assertEquals(2.0, result, 1e-6);
    }

    @Test
    void testConversion_CentimetersToInches() {
        double result = QuantityLength.convert(2.54, LengthUnit.CENTIMETER, LengthUnit.INCH);
        assertEquals(1.0, result, 1e-6);
    }

    @Test
    void testConversion_FeetToYards() {
        double result = QuantityLength.convert(6.0, LengthUnit.FEET, LengthUnit.YARD);
        assertEquals(2.0, result, 1e-6);
    }

    @Test
    void testConversion_ZeroValue() {
        double result = QuantityLength.convert(0.0, LengthUnit.FEET, LengthUnit.INCH);
        assertEquals(0.0, result, 1e-6);
    }

    @Test
    void testConversion_NegativeValue() {
        double result = QuantityLength.convert(-1.0, LengthUnit.FEET, LengthUnit.INCH);
        assertEquals(-12.0, result, 1e-6);
    }

    @Test
    void testConversion_RoundTrip() {
        double original = 5.0;
        double converted = QuantityLength.convert(original, LengthUnit.FEET, LengthUnit.INCH);
        double back = QuantityLength.convert(converted, LengthUnit.INCH, LengthUnit.FEET);
        assertEquals(original, back, 1e-6);
    }

    @Test
    void testConversion_InvalidUnitThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.convert(1.0, null, LengthUnit.INCH));
    }

    @Test
    void testConversion_NaNOrInfiniteThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.convert(Double.NaN, LengthUnit.FEET, LengthUnit.INCH));
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.convert(Double.POSITIVE_INFINITY, LengthUnit.FEET, LengthUnit.INCH));
    }

    @Test
    void testConversion_SameUnitReturnsOriginal() {
        double result = QuantityLength.convert(5.0, LengthUnit.FEET, LengthUnit.FEET);
        assertEquals(5.0, result, 1e-6);
    }

    @Test
    void testConversion_PrecisionTolerance() {
        double result = QuantityLength.convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH);
        assertEquals(0.393701, result, 1e-6);
    }
}
