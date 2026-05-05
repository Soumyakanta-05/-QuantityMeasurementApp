package com.apps.quantitymeasurement;
class Main {

    public static void main(String[] args) {

        System.out.println("===== LENGTH OPERATIONS (UC8) =====");

        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(12.0, LengthUnit.INCHES);

        // Equality
        System.out.println("1 ft == 12 in → " + l1.equals(l2));

        // Conversion
        System.out.println("1 ft to inches → " + l1.convertTo(LengthUnit.INCHES));

        // Addition
        System.out.println("1 ft + 12 in → " + l1.add(l2));

        // Addition with target unit
        System.out.println("1 ft + 12 in (in inches) → "
                + l1.add(l2, LengthUnit.INCHES));

        System.out.println("\n===== WEIGHT OPERATIONS (UC9) =====");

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

        // Addition with target unit
        System.out.println("1 kg + 1000 g (in grams) → "
                + w1.add(w2, WeightUnit.GRAM));

        System.out.println("2 lb + 1 kg (in pounds) → "
                + new Weight(2, WeightUnit.POUND)
                .add(new Weight(1, WeightUnit.KILOGRAM), WeightUnit.POUND));

        // Edge cases
        System.out.println("\n===== EDGE CASES =====");

        System.out.println("0 kg + 0 g → "
                + new Weight(0, WeightUnit.KILOGRAM)
                .add(new Weight(0, WeightUnit.GRAM)));

        System.out.println("-1 kg == -1000 g → "
                + new Weight(-1, WeightUnit.KILOGRAM)
                .equals(new Weight(-1000, WeightUnit.GRAM)));

        // Type safety demonstration
        System.out.println("\n===== TYPE SAFETY =====");
        System.out.println("Weight vs Length comparison not allowed (returns false)");
        System.out.println("Example: Weight(1kg) != Length(1ft)");

    }}