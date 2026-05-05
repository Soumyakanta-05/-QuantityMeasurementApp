package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    // ===== LENGTH METHODS (UC8) =====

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

    // ===== WEIGHT METHODS (UC9) =====

    public static boolean demonstrateWeightEquality(Weight w1, Weight w2) {
        return w1.equals(w2);
    }

    public static boolean demonstrateWeightComparison(double v1, WeightUnit u1,
                                                      double v2, WeightUnit u2) {
        return new Weight(v1, u1).equals(new Weight(v2, u2));
    }

    public static Weight demonstrateWeightConversion(double value,
                                                     WeightUnit from,
                                                     WeightUnit to) {
        return new Weight(value, from).convertTo(to);
    }

    public static Weight demonstrateWeightConversion(Weight weight,
                                                     WeightUnit to) {
        return weight.convertTo(to);
    }

    public static Weight demonstrateWeightAddition(Weight w1, Weight w2) {
        return w1.add(w2);
    }

    public static Weight demonstrateWeightAddition(Weight w1,
                                                   Weight w2,
                                                   WeightUnit target) {
        return w1.add(w2, target);
    }

    // ===== MAIN METHOD =====

    public static void main(String[] args) {

        System.out.println("===== LENGTH OPERATIONS =====");

        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);

        // Conversion
        System.out.println("Convert: " + l1.convertTo(LengthUnit.INCHES));

        // Addition
        System.out.println("Add (default): " + l1.add(l2));
        System.out.println("Add (in inches): " + l1.add(l2, LengthUnit.INCHES));
        System.out.println("Add (in yards): " + l1.add(l2, LengthUnit.YARDS));

        // Equality
        Length l3 = new Length(36.0, LengthUnit.INCHES);
        Length l4 = new Length(1.0, LengthUnit.YARDS);
        System.out.println("Equality: " + l3.equals(l4));

        // Edge case
        Length l5 = new Length(5.0, LengthUnit.FEET);
        Length l6 = new Length(-2.0, LengthUnit.FEET);
        System.out.println("Negative Add: " + l5.add(l6));

        // ===============================

        System.out.println("\n===== WEIGHT OPERATIONS =====");

        Weight w1 = new Weight(1.0, WeightUnit.KILOGRAM);
        Weight w2 = new Weight(1000.0, WeightUnit.GRAM);
        Weight w3 = new Weight(2.20462, WeightUnit.POUND);

        // Equality
        System.out.println("1 kg == 1000 g → " + w1.equals(w2));
        System.out.println("1 kg == 2.20462 lb → " + w1.equals(w3));

        // Conversion
        System.out.println("1 kg to grams → " + w1.convertTo(WeightUnit.GRAM));
        System.out.println("500 g to pounds → "
                + new Weight(500, WeightUnit.GRAM).convertTo(WeightUnit.POUND));

        // Addition
        System.out.println("1 kg + 1000 g → " + w1.add(w2));
        System.out.println("1 kg + 1000 g (in grams) → "
                + w1.add(w2, WeightUnit.GRAM));

        System.out.println("2 lb + 1 kg (in pounds) → "
                + new Weight(2, WeightUnit.POUND)
                .add(new Weight(1, WeightUnit.KILOGRAM), WeightUnit.POUND));

        // Edge cases
        System.out.println("0 kg + 0 g → "
                + new Weight(0, WeightUnit.KILOGRAM)
                .add(new Weight(0, WeightUnit.GRAM)));

        System.out.println("-1 kg == -1000 g → "
                + new Weight(-1, WeightUnit.KILOGRAM)
                .equals(new Weight(-1000, WeightUnit.GRAM)));

        System.out.println("\nType Safety: Weight and Length cannot be compared");
    }
}