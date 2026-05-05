package com.apps.quantitymeasurement;

public class Main {

    // ---------- UC1: Feet ----------
    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;

            if (obj == null || this.getClass() != obj.getClass()) return false;

            Feet other = (Feet) obj;

            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ---------- UC2: Inches ----------
    static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;

            if (obj == null || this.getClass() != obj.getClass()) return false;

            Inches other = (Inches) obj;

            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ---------- Separate method for Feet equality ----------
    public static void demonstrateFeetEquality() {

        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);

        boolean result = f1.equals(f2);

        System.out.println("Input: 1.0 ft and 1.0 ft");

        if (result) {
            System.out.println("Output: Equal (true)");
        } else {
            System.out.println("Output: Not Equal (false)");
        }
    }

    // ---------- Separate method for Inches equality ----------
    public static void demonstrateInchesEquality() {

        Inches i1 = new Inches(1.0);
        Inches i2 = new Inches(1.0);

        boolean result = i1.equals(i2);

        System.out.println("Input: 1.0 inch and 1.0 inch");

        if (result) {
            System.out.println("Output: Equal (true)");
        } else {
            System.out.println("Output: Not Equal (false)");
        }
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {

        // UC2 execution
        demonstrateInchesEquality();
        demonstrateFeetEquality();
    }
}