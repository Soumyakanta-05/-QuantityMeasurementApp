package com.apps.quantitymeasurement;

public class Length {

    private final double value;
    private final LengthUnit unit;

    // Base unit = inches
    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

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
        if (unit == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.value = value;
        this.unit = unit;
    }

    // Convert to base unit (inches)
    private double convertToBaseUnit() {
        return value * unit.getConversionFactor();
    }

    // Convert from base to target unit
    private double convertFromBase(double baseValue, LengthUnit target) {
        double result = baseValue / target.getConversionFactor();
        return Math.round(result * 100.0) / 100.0;
    }

    // UC5: Static conversion
    public static double convert(double value, LengthUnit from, LengthUnit to) {
        if (from == null || to == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        double base = value * from.getConversionFactor();
        return base / to.getConversionFactor();
    }

    // UC5: Instance conversion
    public Length convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double base = convertToBaseUnit();
        double converted = convertFromBase(base, targetUnit);
        return new Length(converted, targetUnit);
    }

    // UC6: Addition
    public Length add(Length that) {
        if (that == null) {
            throw new IllegalArgumentException("Length cannot be null");
        }

        double sumBase = this.convertToBaseUnit() + that.convertToBaseUnit();
        double resultValue = convertFromBase(sumBase, this.unit);

        return new Length(resultValue, this.unit);
    }

    // Equality
    private boolean compare(Length that) {
        return Double.compare(this.convertToBaseUnit(),
                that.convertToBaseUnit()) == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Length)) return false;
        Length that = (Length) o;
        return compare(that);
    }

    @Override
    public int hashCode() {
        return Double.hashCode(convertToBaseUnit());
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit);
    }
}