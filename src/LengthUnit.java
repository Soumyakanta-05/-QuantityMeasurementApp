package com.apps.quantitymeasurement;

public enum LengthUnit {

    FEET(12.0),
    INCHES(1.0),
    YARDS(36.0),
    CENTIMETERS(0.393701);

    private final double conversionFactor; // relative to inches (base unit)

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }

    // Convert value from this unit → base unit (inches)
    public double convertToBaseUnit(double value) {
        double result = value * conversionFactor;
        return round(result);
    }

    // Convert value from base unit (inches) → this unit
    public double convertFromBaseUnit(double baseValue) {
        double result = baseValue / conversionFactor;
        return round(result);
    }

    // Utility for rounding
    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}