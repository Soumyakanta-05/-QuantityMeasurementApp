package com.apps.quantitymeasurement;

public class Length {

    private final double value;
    private final LengthUnit unit;

    // Base unit = INCHES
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
            throw new IllegalArgumentException("Invalid value or unit");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    // Convert to base unit (INCHES)
    private double convertToBaseUnit() {
        return this.value * this.unit.getConversionFactor();
    }

    // Convert from base unit to target unit
    private double convertFromBase(double baseValue, LengthUnit targetUnit) {
        return Math.round((baseValue / targetUnit.getConversionFactor()) * 100.0) / 100.0;
    }

    // ================= UC5 =================
    public Length convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        double base = convertToBaseUnit();
        double converted = convertFromBase(base, targetUnit);

        return new Length(converted, targetUnit);
    }

    // ================= UC6 =================
    // Add → result in THIS unit
    public Length add(Length that) {
        if (that == null) {
            throw new IllegalArgumentException("Length cannot be null");
        }
        return addAndConvert(that, this.unit);
    }

    // ================= UC7 =================
    // Add → result in TARGET unit
    public Length add(Length that, LengthUnit targetUnit) {
        if (that == null || targetUnit == null) {
            throw new IllegalArgumentException("Invalid input");
        }
        return addAndConvert(that, targetUnit);
    }

    // Common logic (used by UC6 & UC7)
    private Length addAndConvert(Length that, LengthUnit targetUnit) {
        double base1 = this.convertToBaseUnit();
        double base2 = that.convertToBaseUnit();

        double sumBase = base1 + base2;

        double result = convertFromBase(sumBase, targetUnit);

        return new Length(result, targetUnit);
    }

    // ================= Equality =================
    private boolean compare(Length that) {
        return Double.compare(
                Math.round(this.convertToBaseUnit() * 100.0),
                Math.round(that.convertToBaseUnit() * 100.0)
        ) == 0;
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
        return Double.hashCode(Math.round(convertToBaseUnit() * 100.0));
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit);
    }
}