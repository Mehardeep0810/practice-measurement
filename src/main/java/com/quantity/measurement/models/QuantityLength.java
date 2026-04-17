package com.quantity.measurement.models;

import com.quantity.measurement.enums.LengthUnit;

public class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid value: NaN or Infinity");
        }
        if (source == null || target == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }
        // Step 1: convert to base (feet)
        double valueInFeet = source.toFeet(value);
        // Step 2: convert to target
        return valueInFeet / target.getConversionFactor();
    }

    public double convertTo(LengthUnit target) {
        return convert(this.value, this.unit, target);
    }
}
