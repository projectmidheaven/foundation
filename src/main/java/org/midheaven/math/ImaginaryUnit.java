package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;

@ValueClass
final class ImaginaryUnit implements Complex {
    
    private final int sign;
    
    ImaginaryUnit(int sign){
        this.sign = sign;
    }
    
    @Override
    public boolean equals(Object other){
        return (other instanceof Complex that)
                   && that.isZero() && that.imaginary().isOne();
    }
    
    @Override
    public int hashCode(){
        return 1;
    }
    
    
    @Override
    public Rational magnitude() {
        return Rational.ONE;
    }
    
    @Override
    public Angle phase() {
        return Angle.ofDegrees(90);
    }
    
    @Override
    public Complex conjugate() {
        return new ImaginaryUnit(-sign);
    }
    
    @Override
    public Complex negate() {
        return new ImaginaryUnit(-sign);
    }
    
    @Override
    public boolean isZero() {
        return false;
    }
    
    @Override
    public @NotNullable Complex abs() {
        return Complex.I;
    }
    
    @Override
    public @NotNullable Complex minus(@NotNullable Complex other) {
        if (other instanceof  ImaginaryUnit i) {
            if (this.sign == i.sign){
                return Complex.ZERO;
            } else {
                return new RetangularComplex(Rational.ZERO, Rational.of(2).times(this.sign));
            }
        }
        // i - z = -z + i
        return other.negate().plus(this);
    }
    
    @Override
    public @NotNullable Complex plus(@NotNullable Complex other) {
        if (other instanceof  ImaginaryUnit i) {
            if (this.sign != i.sign){
                return Complex.ZERO;
            } else {
                return new RetangularComplex(Rational.ZERO, Rational.of(2).times(this.sign));
            }
        }
        // i + z = z + i
        return other.plus(this);
    }
    
    @Override
    public @NotNullable Complex invert() {
        return new ImaginaryUnit(-sign);
    }
    
    @Override
    public @NotNullable Complex over(@NotNullable Complex other) {
        // i / z = - 1 / iz
        return this.times(other).negate().invert();
    }
    
    @Override
    public boolean isReal() {
        return false;
    }
    
    @Override
    public boolean isImaginary() {
        return true;
    }
    
    @Override
    public Rational real() {
        return Rational.ZERO;
    }
    
    @Override
    public Rational imaginary() {
        return Rational.ONE;
    }
    
    @Override
    public boolean isOne() {
        return false;
    }
    
    @Override
    public boolean isImaginaryOne() {
        return true;
    }
    
    @Override
    public @NotNullable Complex times(@NotNullable Complex other) {
        if (other instanceof ImaginaryUnit){
            return new RetangularComplex(Rational.NEGATIVE_ONE, Rational.ZERO);
        } else  if (other instanceof PolarComplex r){
            return new PolarComplex(r.magnitude, r.phase().plus(this.phase()));
        }
        return new RetangularComplex(other.imaginary().negate(), other.real());
    }
}
