package com.practice.practice_measurement;

import com.quantity.measurement.enums.LengthUnit;
import com.quantity.measurement.models.QuantityLength;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticeMeasurementApplication {
    public static void main(String[] args) {
        SpringApplication.run(PracticeMeasurementApplication.class, args);

        double inches = QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCH);
        System.out.println("1 foot = " + inches + " inches"); // 12.0

        double yards = QuantityLength.convert(36.0, LengthUnit.INCH, LengthUnit.YARD);
        System.out.println("36 inches = " + yards + " yards"); // 1.0

        double cm = QuantityLength.convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH);
        System.out.println("1 cm = " + cm + " inches"); // ~0.393701
    }
}