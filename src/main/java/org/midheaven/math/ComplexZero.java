package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;

@ValueClass
final class ComplexZero implements Complex {
    
    @Override
    public Rational magnitude() {
        return Rational.ZERO;
    }
    
    @Override
    public boolean equals(Object other){
        return (other instanceof Complex that) && that.isZero();
    }
    
    @Override
    public String toString(){
        return "0 + i0";
    }
    
    @Override
    public int hashCode(){
        return 0;
    }
    
    @Override
    public Angle phase() {
        return Angle.ZERO; // indeterminate, but use zero
    }
    
    @Override
    public Complex conjugate() {
        return this;
    }
    
    @Override
    public Complex negate() {
        return this;
    }
    
    @Override
    public boolean isZero() {
        return true;
    }
    
    @Override
    public @NotNullable Complex abs() {
        return this;
    }
    
    @Override
    public @NotNullable Complex minus(@NotNullable Complex other) {
        return other.negate();
    }
    
    @Override
    public @NotNullable Complex plus(@NotNullable Complex other) {
        return other;
    }
    
    @Override
    public @NotNullable Complex invert() {
        throw ArithmeticExceptions.divisionByZero();
    }
    
    @Override
    public @NotNullable Complex over(@NotNullable Complex other) {
        if (other.isZero()){
            throw ArithmeticExceptions.divisionByZero();
        }
        return this;
    }
    
    @Override
    public boolean isReal() {
        return true;
    }
    
    @Override
    public boolean isImaginary() {
        return false;
    }
    
    @Override
    public Rational real() {
        return Rational.ZERO;
    }
    
    @Override
    public Rational imaginary() {
        return Rational.ZERO;
    }
    
    @Override
    public boolean isOne() {
        return false;
    }
    
    @Override
    public boolean isImaginaryOne() {
        return false;
    }
    
    @Override
    public @NotNullable Complex times(@NotNullable Complex other) {
       return this;
    }
}
