/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing the multiplication of two expressions.
 * Represents the binary operation: left * right
 */
public class Times implements Expression {
    
    private final Expression left;
    private final Expression right;
    
    // Abstraction function:
    //   AF(left, right) = the expression "left * right"
    // Representation invariant:
    //   left != null && right != null
    // Safety from rep exposure:
    //   All fields are private and final
    //   Expression is immutable, so no need for defensive copying
    
    /**
     * Creates a new Times expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Times(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Operands must not be null");
        }
        this.left = left;
        this.right = right;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert left != null : "left operand must not be null";
        assert right != null : "right operand must not be null";
    }
    
    @Override
    public String toString() {
        // Recursively build the string representation
        // Use parentheses to make the grouping explicit
        return "(" + left.toString() + " * " + right.toString() + ")";
    }
    
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) {
            return false;
        }
        Times that = (Times) thatObject;
        // Structural equality: both operands must be equal in order
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    @Override
    public int hashCode() {
        // Combine hash codes of left and right with different weights
        // to ensure (a * b) and (b * a) have different hash codes
        return 43 * left.hashCode() + right.hashCode();
    }
}
