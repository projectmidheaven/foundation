package org.midheaven.math;

/**
 * Represents Arithmetic Exceptions.
 */
public class ArithmeticExceptions {
    
  
    public static ArithmeticException divisionByZero(){
        return new ArithmeticException("Cannot divide be zero");
    }
    
    public static ArithmeticException integerInversion(){
        return new ArithmeticException("Cannot invert an Int. Convert to Rational first.");
    }
    
    public static ArithmeticException squareRootOfNegative(){
        return new ArithmeticException("Cannot take the square root of a negative");
    }
    
}
