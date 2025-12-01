/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 */
public class ExpressionTest {

    // Testing strategy
    //   Partition the inputs as follows:
    //
    //   For Number:
    //     - value: 0, positive integer, positive decimal
    //     - toString(): integer vs decimal representation
    //     - equals(): same value, different value, different type
    //     - hashCode(): equal objects have equal hash codes
    //
    //   For Variable:
    //     - name: single letter, multiple letters, mixed case
    //     - toString(): returns the name
    //     - equals(): same name, different name, different type
    //     - hashCode(): equal objects have equal hash codes
    //
    //   For Plus:
    //     - operands: Number+Number, Variable+Variable, Number+Variable, 
    //                 nested expressions
    //     - toString(): format with parentheses and spaces
    //     - equals(): same structure, different structure, different order
    //     - hashCode(): equal objects have equal hash codes
    //
    //   For Times:
    //     - operands: Number*Number, Variable*Variable, Number*Variable,
    //                 nested expressions
    //     - toString(): format with parentheses and spaces
    //     - equals(): same structure, different structure, different order
    //     - hashCode(): equal objects have equal hash codes
    //
    //   For structural equality:
    //     - Same expression with different concrete syntax (whitespace, parentheses)
    //     - Numbers: 1 vs 1.0 vs 1.000
    //     - Order matters: a+b vs b+a
    //     - Grouping matters for complex expressions
    
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // ========== Tests for Number ==========
    
    @Test
    public void testNumberZero() {
        Expression zero = new Number(0);
        assertEquals("0", zero.toString());
    }
    
    @Test
    public void testNumberPositiveInteger() {
        Expression five = new Number(5);
        assertEquals("5", five.toString());
    }
    
    @Test
    public void testNumberPositiveDecimal() {
        Expression pi = new Number(3.14);
        assertEquals("3.14", pi.toString());
    }
    
    @Test
    public void testNumberEqualsItself() {
        Expression num = new Number(42);
        assertTrue(num.equals(num));
    }
    
    @Test
    public void testNumberEqualsSameValue() {
        Expression num1 = new Number(42);
        Expression num2 = new Number(42);
        assertTrue(num1.equals(num2));
        assertTrue(num2.equals(num1));
    }
    
    @Test
    public void testNumberEqualsIntegerAndDecimal() {
        Expression int1 = new Number(1);
        Expression dec1 = new Number(1.0);
        Expression dec1000 = new Number(1.000);
        assertTrue(int1.equals(dec1));
        assertTrue(dec1.equals(dec1000));
        assertTrue(int1.equals(dec1000));
    }
    
    @Test
    public void testNumberNotEqualsDifferentValue() {
        Expression num1 = new Number(42);
        Expression num2 = new Number(43);
        assertFalse(num1.equals(num2));
    }
    
    @Test
    public void testNumberNotEqualsDifferentType() {
        Expression num = new Number(42);
        Expression var = new Variable("x");
        assertFalse(num.equals(var));
    }
    
    @Test
    public void testNumberHashCodeConsistent() {
        Expression num1 = new Number(42);
        Expression num2 = new Number(42);
        assertEquals(num1.hashCode(), num2.hashCode());
    }
    
    @Test
    public void testNumberHashCodeIntegerDecimalEqual() {
        Expression int1 = new Number(1);
        Expression dec1 = new Number(1.0);
        assertEquals(int1.hashCode(), dec1.hashCode());
    }
    
    // ========== Tests for Variable ==========
    
    @Test
    public void testVariableSingleLetter() {
        Expression x = new Variable("x");
        assertEquals("x", x.toString());
    }
    
    @Test
    public void testVariableMultipleLetters() {
        Expression foo = new Variable("foo");
        assertEquals("foo", foo.toString());
    }
    
    @Test
    public void testVariableMixedCase() {
        Expression var = new Variable("fooBar");
        assertEquals("fooBar", var.toString());
    }
    
    @Test
    public void testVariableEqualsItself() {
        Expression var = new Variable("x");
        assertTrue(var.equals(var));
    }
    
    @Test
    public void testVariableEqualsSameName() {
        Expression var1 = new Variable("x");
        Expression var2 = new Variable("x");
        assertTrue(var1.equals(var2));
        assertTrue(var2.equals(var1));
    }
    
    @Test
    public void testVariableNotEqualsDifferentName() {
        Expression x = new Variable("x");
        Expression y = new Variable("y");
        assertFalse(x.equals(y));
    }
    
    @Test
    public void testVariableCaseSensitive() {
        Expression x = new Variable("x");
        Expression X = new Variable("X");
        assertFalse(x.equals(X));
    }
    
    @Test
    public void testVariableNotEqualsDifferentType() {
        Expression var = new Variable("x");
        Expression num = new Number(1);
        assertFalse(var.equals(num));
    }
    
    @Test
    public void testVariableHashCodeConsistent() {
        Expression var1 = new Variable("x");
        Expression var2 = new Variable("x");
        assertEquals(var1.hashCode(), var2.hashCode());
    }
    
    // ========== Tests for Plus ==========
    
    @Test
    public void testPlusNumberPlusNumber() {
        Expression expr = new Plus(new Number(1), new Number(2));
        assertEquals("(1 + 2)", expr.toString());
    }
    
    @Test
    public void testPlusVariablePlusVariable() {
        Expression expr = new Plus(new Variable("x"), new Variable("y"));
        assertEquals("(x + y)", expr.toString());
    }
    
    @Test
    public void testPlusNumberPlusVariable() {
        Expression expr = new Plus(new Number(1), new Variable("x"));
        assertEquals("(1 + x)", expr.toString());
    }
    
    @Test
    public void testPlusNestedLeft() {
        Expression expr = new Plus(
            new Plus(new Number(1), new Number(2)),
            new Number(3)
        );
        assertEquals("((1 + 2) + 3)", expr.toString());
    }
    
    @Test
    public void testPlusNestedRight() {
        Expression expr = new Plus(
            new Number(1),
            new Plus(new Number(2), new Number(3))
        );
        assertEquals("(1 + (2 + 3))", expr.toString());
    }
    
    @Test
    public void testPlusEqualsItself() {
        Expression expr = new Plus(new Number(1), new Variable("x"));
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testPlusEqualsSameStructure() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusNotEqualsDifferentOrder() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Variable("x"), new Number(1));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusNotEqualsDifferentGrouping() {
        Expression expr1 = new Plus(
            new Plus(new Number(3), new Number(4)),
            new Number(5)
        ); // (3 + 4) + 5
        Expression expr2 = new Plus(
            new Number(3),
            new Plus(new Number(4), new Number(5))
        ); // 3 + (4 + 5)
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testPlusNotEqualsDifferentType() {
        Expression plus = new Plus(new Number(1), new Number(2));
        Expression times = new Times(new Number(1), new Number(2));
        assertFalse(plus.equals(times));
    }
    
    @Test
    public void testPlusHashCodeConsistent() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    @Test
    public void testPlusHashCodeDifferentForDifferentOrder() {
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Variable("x"), new Number(1));
        // Hash codes should be different (though not strictly required)
        assertNotEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // ========== Tests for Times ==========
    
    @Test
    public void testTimesNumberTimesNumber() {
        Expression expr = new Times(new Number(2), new Number(3));
        assertEquals("(2 * 3)", expr.toString());
    }
    
    @Test
    public void testTimesVariableTimesVariable() {
        Expression expr = new Times(new Variable("x"), new Variable("y"));
        assertEquals("(x * y)", expr.toString());
    }
    
    @Test
    public void testTimesNumberTimesVariable() {
        Expression expr = new Times(new Number(2), new Variable("x"));
        assertEquals("(2 * x)", expr.toString());
    }
    
    @Test
    public void testTimesNestedLeft() {
        Expression expr = new Times(
            new Times(new Number(2), new Number(3)),
            new Number(4)
        );
        assertEquals("((2 * 3) * 4)", expr.toString());
    }
    
    @Test
    public void testTimesNestedRight() {
        Expression expr = new Times(
            new Number(2),
            new Times(new Number(3), new Number(4))
        );
        assertEquals("(2 * (3 * 4))", expr.toString());
    }
    
    @Test
    public void testTimesEqualsItself() {
        Expression expr = new Times(new Number(2), new Variable("x"));
        assertTrue(expr.equals(expr));
    }
    
    @Test
    public void testTimesEqualsSameStructure() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Number(2), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesNotEqualsDifferentOrder() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Variable("x"), new Number(2));
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesNotEqualsDifferentGrouping() {
        Expression expr1 = new Times(
            new Times(new Number(2), new Number(3)),
            new Number(4)
        ); // (2 * 3) * 4
        Expression expr2 = new Times(
            new Number(2),
            new Times(new Number(3), new Number(4))
        ); // 2 * (3 * 4)
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testTimesNotEqualsDifferentType() {
        Expression times = new Times(new Number(2), new Number(3));
        Expression plus = new Plus(new Number(2), new Number(3));
        assertFalse(times.equals(plus));
    }
    
    @Test
    public void testTimesHashCodeConsistent() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Number(2), new Variable("x"));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    @Test
    public void testTimesHashCodeDifferentForDifferentOrder() {
        Expression expr1 = new Times(new Number(2), new Variable("x"));
        Expression expr2 = new Times(new Variable("x"), new Number(2));
        // Hash codes should be different (though not strictly required)
        assertNotEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    // ========== Tests for Mixed Operations ==========
    
    @Test
    public void testMixedPlusAndTimes() {
        // (x + 2) * 3
        Expression expr = new Times(
            new Plus(new Variable("x"), new Number(2)),
            new Number(3)
        );
        assertEquals("((x + 2) * 3)", expr.toString());
    }
    
    @Test
    public void testMixedComplexExpression() {
        // ((3 + 4) * x) + (y * 2)
        Expression expr = new Plus(
            new Times(
                new Plus(new Number(3), new Number(4)),
                new Variable("x")
            ),
            new Times(new Variable("y"), new Number(2))
        );
        assertEquals("(((3 + 4) * x) + (y * 2))", expr.toString());
    }
    
    @Test
    public void testStructuralEqualityExample1() {
        // 1 + x should equal itself regardless of concrete syntax
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1.0), new Variable("x"));
        assertTrue(expr1.equals(expr2));
    }
    
    @Test
    public void testStructuralEqualityExample2() {
        // Test that observational equality holds
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Number(1), new Variable("x"));
        assertEquals(expr1.toString(), expr2.toString());
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
}
