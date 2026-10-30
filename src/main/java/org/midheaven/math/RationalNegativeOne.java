package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;

import java.math.BigDecimal;

@ValueClass
/**
 * Represents Rational Negative One.
 */
final class RationalNegativeOne implements Rational{
    
    @Override
    public int toInt() {
        return -1;
    }
    
    @Override
    public long toLong() {
        return -1;
    }
    
    @Override
    public boolean equals(Object other) {
        return this == other || (other instanceof Rational that && that.isNegativeOne());
    }
    
    @Override
    public int hashCode() {
        return -1;
    }
    
    @Override
    public String toString() {
        return "-1";
    }
    
    
    @Override
    public boolean isNegativeOne() {
        return true;
    }
    
    
    @Override
    public Int numerator() {
        return Int.NEGATIVE_ONE;
    }
    
    
    @Override
    public Int denominator() {
        return Int.ONE;
    }
    
    
    @Override
    public Rational square() {
        return Rational.ONE;
    }
    
    
    @Override
    public Rational cube() {
        return this;
    }
    
    
    @Override
    public BigDecimal toBigDecimal() {
        return BigDecimal.ONE.negate();
    }
    
   
    @Override
    public Rational floor() {
        return this;
    }
    
    
    @Override
    public Rational ceil() {
        return this;
    }
    
    @Override
    public boolean isWhole() {
        return true;
    }
    
    
    @Override
    public Rational increment() {
        return Rational.ZERO;
    }
    
    
    @Override
    public Rational decrement() {
        return new WholeRational(2);
    }
    
    @Override
    public Rational squareRoot() {
        throw ArithmeticExceptions.squareRootOfNegative();
    }
    
    @Override
    public int compareTo(long other) {
        return Long.compare(-1, other);
    }
    
    @Override
    public int compareTo(Rational o) {
        return -o.denominator().compareTo(o.numerator());
    }
    
    @Override
    public int sign() {
        return -1;
    }
    
    @Override
    public Rational negate() {
        return Rational.ONE;
    }
    
    @Override
    public boolean isZero() {
        return false;
    }
    
    @Override
    public boolean isPositive() {
        return false;
    }
    
    @Override
    public boolean isNegative() {
        return true;
    }
    
    @Override
    public Rational plus( Rational other) {
        return other.decrement();
    }
    
    @Override
    public Rational minus( Rational other) {
        // -1 - n/d <=> -(d+n)/ d
        return other.denominator().plus(other.numerator()).negate().over(other.denominator());
    }
    
    @Override
    public Rational invert() {
        return this;
    }
    
    @Override
    public boolean isOne() {
        return false;
    }
    
    
    @Override
    public Rational times( Rational other) {
        return other.negate();
    }
    
    public @NotNullable Rational raisedTo(int exponent) {
        // (-1)^n = 1 if n is even, and -1 if n is odd
        if (exponent % 2 == 0){
            return Rational.ONE;
        } else {
            return this;
        }
    }
    
    @Override
    public @NotNullable Rational raisedTo(@NotNullable Rational exponent) {
        if (exponent.isWhole()){
            return raisedTo(exponent.toInt());
        } else {
            throw ArithmeticExceptions.raiseNegative();
        }
    }
}
