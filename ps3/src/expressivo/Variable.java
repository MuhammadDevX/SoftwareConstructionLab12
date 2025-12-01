/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable type representing a variable in an expression.
 * Variables are case-sensitive nonempty strings of letters.
 */
public class Variable implements Expression {
    
    private final String name;
    
    // Abstraction function:
    //   AF(name) = a variable with the identifier 'name'
    // Representation invariant:
    //   name is nonempty and contains only letters (a-z, A-Z)
    // Safety from rep exposure:
    //   All fields are private and final
    //   String is immutable, so no need for defensive copying
    
    /**
     * Creates a new Variable expression.
     * @param name the variable name, must be nonempty and contain only letters
     */
    public Variable(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Variable name must be nonempty");
        }
        if (!name.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Variable name must contain only letters");
        }
        this.name = name;
        checkRep();
    }
    
    /**
     * Check that the rep invariant is maintained.
     */
    private void checkRep() {
        assert name != null : "name must not be null";
        assert !name.isEmpty() : "name must be nonempty";
        assert name.matches("[a-zA-Z]+") : "name must contain only letters";
    }
    
    @Override
    public String toString() {
        return name;
    }
    
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Variable)) {
            return false;
        }
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
