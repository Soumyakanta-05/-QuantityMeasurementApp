package com.apps.quantitymeasurement;

public class Main{

    // UC3/UC4: Equality
    public static boolean demonstrateLengthEquality(Length l1, Length l2) {
        return l1.equals(l2);
    }

    // UC5: Conversion (method 1)
    public static Length demonstrateLengthConversion(
            double value,
            Length.LengthUnit from,
            Length.LengthUnit to) {

        Length l = new Length(value, from);
        return l.convertTo(to);
    }

    // UC5: Conversion (method 2 - overloaded)
    public static Length demonstrateLengthConversion(
            Length length,
            Length.LengthUnit to) {

        return length.convertTo(to);
    }

    // UC6: Addition
    public static Length demonstrateLengthAddition(Length l1, Length l2) {
        return l1.add(l2);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // ✅ Equality checks
        System.out.println("Equality:");
        System.out.println(demonstrateLengthEquality(
                new Length(1.0, Length.LengthUnit.FEET),
                new Length(12.0, Length.LengthUnit.INCHES)));

        // ✅ Conversion
        System.out.println("\nConversion:");
        System.out.println(demonstrateLengthConversion(
                3.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));

        System.out.println(demonstrateLengthConversion(
                1.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET));

        // ✅ Addition
        System.out.println("\nAddition:");

        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(12.0, Length.LengthUnit.INCHES);

        System.out.println(l1 + " + " + l2 + " = " +
                demonstrateLengthAddition(l1, l2));

        Length l3 = new Length(12.0, Length.LengthUnit.INCHES);
        Length l4 = new Length(1.0, Length.LengthUnit.FEET);

        System.out.println(l3 + " + " + l4 + " = " +
                demonstrateLengthAddition(l3, l4));

        Length l5 = new Length(1.0, Length.LengthUnit.YARDS);
        Length l6 = new Length(3.0, Length.LengthUnit.FEET);

        System.out.println(l5 + " + " + l6 + " = " +
                demonstrateLengthAddition(l5, l6));
    }
}