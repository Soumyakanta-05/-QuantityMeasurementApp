public class length {
    package com.apps.quantitymeasurement;

    public class Length {

        // Instance variables
        private double value;
        private LengthUnit unit;

        // Enum for units (base unit = inches)
        public enum LengthUnit {
            FEET(12.0),
            INCHES(1.0);

            private final double conversionFactor;

            LengthUnit(double conversionFactor) {
                this.conversionFactor = conversionFactor;
            }

            public double getConversionFactor() {
                return conversionFactor;
            }
        }

        // Constructor
        public Length(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (inches)
        private double convertToBaseUnit() {
            return this.value * this.unit.getConversionFactor();
        }

        // Compare two Length objects
        public boolean compare(Length thatLength) {
            if (thatLength == null) return false;
            return Double.compare(this.convertToBaseUnit(),
                    thatLength.convertToBaseUnit()) == 0;
        }

        // Override equals()
        @Override
        public boolean equals(Object o) {

            // Same reference
            if (this == o) return true;

            // Null or different class
            if (o == null || getClass() != o.getClass()) return false;

            // Typecast
            Length that = (Length) o;

            // Compare values
            return this.compare(that);
        }

        // Optional: override hashCode (good practice)
        @Override
        public int hashCode() {
            return Double.hashCode(convertToBaseUnit());
        }

        // Main method (testing)
        public static void main(String[] args) {
            Length length1 = new Length(1.0, LengthUnit.FEET);
            Length length2 = new Length(12.0, LengthUnit.INCHES);

            System.out.println("Are lengths equal? " + length1.equals(length2));
        }
    }
}
