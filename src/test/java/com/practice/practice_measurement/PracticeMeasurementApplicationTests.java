package com.practice.practice_measurement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PracticeMeasurementApplicationTests {

    @Test
    void testFeetEquality_SameValue() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(12.5);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(12.5);
        assertEquals(f1, f2);
    }

    @Test
    void testFeetInEquality_DifferentValue(){
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(12.5);
        PracticeMeasurementApplication.Feet f2 = new PracticeMeasurementApplication.Feet(3.0);
        assertEquals(f1,f2);
    }

    @Test
    void testFeetNullable_NullValue(){
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(15.0);
        assertFalse(f1.equals(null));
    }

    @Test
    void testFeetTypeMismatch() {
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(20.5);
        assertFalse(f1.equals("Mehar"));
    }

    @Test
    void testFeetSameReference(){
        PracticeMeasurementApplication.Feet f1 = new PracticeMeasurementApplication.Feet(20.5);
        assertTrue(f1.equals(f1));
    }

}
