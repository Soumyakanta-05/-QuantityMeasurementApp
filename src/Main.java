package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    // Method 1 (overloaded)
    public static Length demonstrateLengthConversion(
            double value,
            Length.LengthUnit from,
            Length.LengthUnit to) {

        Length l = new Length(value, from);
        return l.convertTo(to);
    }

    // Method 2 (overloaded)
    public static Length demonstrateLengthConversion(
            Length length,
            Length.LengthUnit to) {

        return length.convertTo(to);
    }

    public static void main(String[] args) {

        System.out.println(demonstrateLengthConversion(
                1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));

        System.out.println(demonstrateLengthConversion(
                3.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET));

        System.out.println(demonstrateLengthConversion(
                36.0, Length.LengthUnit.INCHES, Length.LengthUnit.YARDS));

        Length yard = new Length(2.0, Length.LengthUnit.YARDS);
        System.out.println(demonstrateLengthConversion(
                yard, Length.LengthUnit.INCHES));
    }
}