package com.practice.practice_measurement;

import com.quantity.measurement.enums.LengthUnit;
import com.quantity.measurement.models.QuantityLength;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticeMeasurementApplication {
    public static void main(String[] args) {
        SpringApplication.run(PracticeMeasurementApplication.class, args);

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

        System.out.println("Are they equal? " + q1.equals(q2)); // true
    }
}