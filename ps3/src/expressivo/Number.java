/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing a numeric constant in an expression.
 * Numeric constants are nonnegative integers or floating-point numbers.
 */
public class Number implements Expression {
    
    private final double value;
    
    // Abstraction function:
    //   AF(value) = the numeric constant with the value 'value'
    // Representation invariant:
    //   value >= 0
    // Safety from rep exposure:
    //   All fields are private, final, and immutable (double is immutable)
    
    /**
     * Creates a new Number expression.
     * @param value the numeric value, must be nonnegative
     */
    public Number(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Number must be nonnegative");
        }
        this.value = value;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert value >= 0 : "value must be nonnegative";
    }
    
    @Override
    public String toString() {
        // Format the number cleanly: if it's an integer value, don't show decimal point
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.format("%.0f", value);
        } else {
            return String.valueOf(value);
        }
    }
    
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) {
            return false;
        }
        Number that = (Number) thatObject;
        // Compare with a small epsilon for floating-point equality
        // But also check if both represent the same integer value
        return Double.compare(this.value, that.value) == 0;
    }
    
    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
