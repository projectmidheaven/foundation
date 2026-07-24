package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;

@ValueClass
final class RetangularComplex implements Complex {
    
    
    final Rational real;
    final Rational imaginary;
    
    RetangularComplex(Rational real, Rational imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }
    
    @Override
    public boolean equals(Object other){
        return (other instanceof Complex that)
            && magnitude().equals(that.magnitude()) && phase().equals(that.phase());
    }
    
    @Override
    public int hashCode(){
        return magnitude().hashCode();
    }
    
    @Override
    public String toString(){
        return real() + (imaginary.isNegative() ? "-i" : "+i") + imaginary.abs();
    }
    
    @Override
    public Rational magnitude() {
        return real.square().plus(imaginary.square()).squareRoot();
    }
    
    @Override
    public Angle phase() {
        return Angle.fromRetangle(real, imaginary);
    }
    
    @Override
    public Complex conjugate() {
        return new RetangularComplex(real, imaginary.negate());
    }
    
    @Override
    public Complex negate() {
        return new RetangularComplex(real.negate(), imaginary.negate());
    }
    
    @Override
    public boolean isZero() {
        return real.isZero() && imaginary.isZero();
    }
    
    @Override
    public @NotNullable Complex abs() {
        return new RetangularComplex(real.abs(), imaginary.abs());
    }
    
    @Override
    public @NotNullable Complex invert() {
        var mag = real.square().plus(imaginary.square());
        return new RetangularComplex(
            real.over(mag),
            imaginary.over(mag).negate()
        );
    }
    
    @Override
    public @NotNullable Complex over(@NotNullable Complex other) {
        if (other instanceof  RetangularComplex) {
            var denominador = other.real().square().plus(other.imaginary().square());
            return new RetangularComplex(
                real.times(other.real()).plus(imaginary.times(other.imaginary())).over(denominador),
                imaginary.times(other.real()).minus(real.times(other.imaginary())).over(denominador)
            );
        } else {
            return new PolarComplex(this.magnitude(), this.phase()).over(other);
        }
      
    }
    
    @Override
    public boolean isReal() {
        return !real.isZero() && imaginary.isZero();
    }
    
    @Override
    public boolean isImaginary() {
        return real.isZero() && !imaginary.isZero();
    }
    
    @Override
    public Rational real() {
        return real;
    }
    
    @Override
    public Rational imaginary() {
        return imaginary;
    }
    
    @Override
    public boolean isOne() {
        return real.isOne() && imaginary.isZero();
    }
    
    @Override
    public boolean isImaginaryOne() {
        return real.isZero() && imaginary.isOne();
    }
    
    @Override
    public @NotNullable Complex times(@NotNullable Complex other) {
        if (other.isZero()){
            return Complex.ZERO;
        } else if (other instanceof ImaginaryUnit){
            return other.times(this);
        }
        
        return new RetangularComplex(
            real.times(other.real()).minus(imaginary.times(other.imaginary())),
            real.times(other.imaginary()).plus(imaginary.times(other.real()))
        );
        
    }
}
