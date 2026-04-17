package com.quantity.measurement.enums;

public enum LengthUnit {
    FEET(1.0),
    INCH(1.0 / 12.0),
    YARD(3.0),
    CENTIMETER(0.393701 / 12.0); // 1 cm = 0.393701 inches = 0.393701/12 feet

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    // Convert a value in this unit to feet
    public double toFeet(double value) {
        return value * conversionFactor;
    }

    // Getter for conversionFactor (needed for UC5 convert method)
    public double getConversionFactor() {
        return conversionFactor;
    }
}


