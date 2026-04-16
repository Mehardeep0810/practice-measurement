package com.practice.practice_measurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PracticeMeasurementApplicationTests {

    @Test
    void testFeetEquality_SameValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(1.0);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(1.0);
        assertEquals(f1, f2);
    }

    @Test
    void testFeetInEquality_DifferentValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(1.0);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(2.0);
        assertNotEquals(f1, f2);
    }

    @Test
    void testInchesEquality_SameValue() {
        PracticeMeasurementApplication.Inches i1 = new PracticeMeasurementApplication.Inches(1.0);
        PracticeMeasurementApplication.Inches i2 = new PracticeMeasurementApplication.Inches(1.0);
        assertEquals(i1, i2);
    }

    @Test
    void testInchesInEquality_DifferentValue() {
        PracticeMeasurementApplication.Inches i1 = new PracticeMeasurementApplication.Inches(1.0);
        PracticeMeasurementApplication.Inches i2 = new PracticeMeasurementApplication.Inches(2.0);
        assertNotEquals(i1, i2);
    }

    @Test
    void testFeetNullComparison() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(1.0);
        assertFalse(f1.equals(null));
    }

    @Test
    void testInchesNullComparison() {
        PracticeMeasurementApplication.Inches i1 = new PracticeMeasurementApplication.Inches(1.0);
        assertFalse(i1.equals(null));
    }

    @Test
    void testFeetSameReference() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(1.0);
        assertTrue(f1.equals(f1));
    }

    @Test
    void testInchesSameReference() {
        PracticeMeasurementApplication.Inches i1 = new PracticeMeasurementApplication.Inches(1.0);
        assertTrue(i1.equals(i1));
    }
}
