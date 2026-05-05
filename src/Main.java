package com.apps.quantitymeasurement;

public class Main {

    // UC4
    public static boolean demonstrateLengthEquality(Length l1, Length l2) {
        return l1.equals(l2);
    }

    // UC5
    public static Length demonstrateLengthConversion(double value,
                                                     Length.LengthUnit from,
                                                     Length.LengthUnit to) {
        return new Length(value, from).convertTo(to);
    }

    public static Length demonstrateLengthConversion(Length length,
                                                     Length.LengthUnit to) {
        return length.convertTo(to);
    }

    // UC6
    public static Length demonstrateLengthAddition(Length l1, Length l2) {
        return l1.add(l2);
    }

    // UC7
    public static Length demonstrateLengthAddition(Length l1,
                                                   Length l2,
                                                   Length.LengthUnit targetUnit) {
        return l1.add(l2, targetUnit);
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(12.0, Length.LengthUnit.INCHES);

        // UC4 - Equality
        System.out.println("Equality: " + demonstrateLengthEquality(l1, l2));

        // UC5 - Conversion
        System.out.println("Convert 1 FEET to INCHES: " +
                demonstrateLengthConversion(1.0,
                        Length.LengthUnit.FEET,
                        Length.LengthUnit.INCHES));

        // UC6 - Addition (result in first unit)
        System.out.println("Addition (default unit): " +
                demonstrateLengthAddition(l1, l2));

        // UC7 - Addition with target unit
        System.out.println("Addition (INCHES): " +
                demonstrateLengthAddition(l1, l2, Length.LengthUnit.INCHES));

        System.out.println("Addition (YARDS): " +
                demonstrateLengthAddition(l1, l2, Length.LengthUnit.YARDS));

        // More cases
        Length l3 = new Length(2.54, Length.LengthUnit.CENTIMETERS);
        Length l4 = new Length(1.0, Length.LengthUnit.INCHES);

        System.out.println("CM + INCH → CM: " +
                demonstrateLengthAddition(l3, l4, Length.LengthUnit.CENTIMETERS));
    }
}