package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;


@ValueClass
/**
 * Defines the contract for Complex.
 */
public sealed interface Complex extends Field<Complex>
    permits ComplexZero, ImaginaryUnit, PolarComplex, RetangularComplex {
    
    static @NotNullable Arithmetic<Complex, Complex> arithmetic(){
        return ComplexArithmetic.INSTANCE;
    }
    
    Complex I = new ImaginaryUnit(1);
    Complex ZERO = new ComplexZero();
    
    static Complex of(long real, long imaginary) {
        if (real == 0) {
            if (imaginary == 0){
                return ZERO;
            } else if (imaginary == 1){
                return I;
            } else if (imaginary == -1){
                return I.negate();
            }
        }
        return new RetangularComplex(Rational.of(real), Rational.of(imaginary));
    }
    static Complex of(Rational real, Rational imaginary) {
        if (real.isZero()) {
            if (imaginary.isZero()){
                return ZERO;
            } else if (imaginary.isOne()){
                return I;
            } else if (imaginary.isNegativeOne()){
                return I.negate();
            }
        }
        return new RetangularComplex(real, imaginary);
    }
    
    static Complex polar(Rational magnitude, Angle phase) {
        return new PolarComplex(magnitude, phase);
    }
    
    Rational magnitude();
    Angle phase();
    
    Complex conjugate();
    
    @Override
    Complex negate();
    
    @Override
    boolean isZero();
    
    @Override
    @NotNullable
    Complex abs();
    
 
    @Override
    default @NotNullable Complex minus(@NotNullable Complex other) {
        return new RetangularComplex(real().minus(other.real()), imaginary().minus(other.imaginary()));
    }
    
    @Override
    default @NotNullable Complex plus(@NotNullable Complex other) {
        return new RetangularComplex(real().plus(other.real()), imaginary().plus(other.imaginary()));
    }
    @Override
    @NotNullable
    Complex invert();
    
    @Override
    @NotNullable
    Complex over(@NotNullable Complex other);
    
    boolean isReal();
    boolean isImaginary();
    
    Rational real();
    Rational imaginary();
    
    @Override
    boolean isOne();
    
    boolean isImaginaryOne();
    
    @Override
    @NotNullable
    Complex times(@NotNullable Complex other);
}