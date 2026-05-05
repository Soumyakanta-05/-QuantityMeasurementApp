package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static boolean demonstrateLengthEquality(Length l1, Length l2) {
        return l1.equals(l2);
    }

    public static Length demonstrateLengthConversion(Length length, LengthUnit toUnit) {
        return length.convertTo(toUnit);
    }

    public static Length demonstrateLengthAddition(Length l1, Length l2) {
        return l1.add(l2);
    }

    public static Length demonstrateLengthAddition(Length l1, Length l2, LengthUnit targetUnit) {
        return l1.add(l2, targetUnit);
    }

    public static void main(String[] args) {

        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);

        // UC5 Conversion
        System.out.println("Convert: " + l1.convertTo(LengthUnit.INCHES));

        // UC6 Addition (default unit)
        System.out.println("Add (default): " + l1.add(l2));

        // UC7 Addition (target unit)
        System.out.println("Add (in inches): " + l1.add(l2, LengthUnit.INCHES));
        System.out.println("Add (in yards): " + l1.add(l2, LengthUnit.YARDS));

        // Equality
        Length l3 = new Length(36.0, LengthUnit.INCHES);
        Length l4 = new Length(1.0, LengthUnit.YARDS);

        System.out.println("Equality: " + l3.equals(l4));

        // Edge cases
        Length l5 = new Length(5.0, LengthUnit.FEET);
        Length l6 = new Length(-2.0, LengthUnit.FEET);

        System.out.println("Negative Add: " + l5.add(l6));
    }
}