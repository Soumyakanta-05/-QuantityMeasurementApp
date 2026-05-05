package com.apps.quantitymeasurement;

public class Main {

    // UC1: Inner class to represent Feet measurement
    static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Override equals() method
        @Override
        public boolean equals(Object obj) {

            // 1. Reflexive check (same object)
            if (this == obj) {
                return true;
            }

            // 2. Null check and type check
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }

            // 3. Type casting
            Feet other = (Feet) obj;

            // 4. Compare values using Double.compare()
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Main method to run UC1
    public static void main(String[] args) {

        // Creating two Feet objects
        Feet value1 = new Feet(1.0);
        Feet value2 = new Feet(1.0);

        // Comparing values
        boolean result = value1.equals(value2);

        // Printing output
        System.out.println("Input: 1.0 ft and 1.0 ft");

        if (result) {
            System.out.println("Output: Equal (true)");
        } else {
            System.out.println("Output: Not Equal (false)");
        }
    }
}