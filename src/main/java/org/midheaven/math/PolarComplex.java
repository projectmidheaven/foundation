package org.midheaven.math;

import org.midheaven.lang.NotNullable;
import org.midheaven.lang.ValueClass;

@ValueClass
final class PolarComplex implements Complex {
    
    final Rational magnitude;
    final Angle phase;
    
    PolarComplex(Rational magnitude, Angle phase) {
        this.magnitude = magnitude;
        this.phase = phase;
    }
    
    @Override
    public boolean equals(Object other){
        return (other instanceof Complex that)
                   && magnitude().equals(that.magnitude()) && phase().equals(that.phase());
    }
    
    @Override
    public String toString(){
        return magnitude.toString() + "e^(" +phase.radians().toString() + ")";
    }
    
    @Override
    public int hashCode(){
        return magnitude().hashCode();
    }
    
    @Override
    public Rational magnitude() {
        return magnitude;
    }
    
    @Override
    public Angle phase() {
        return phase;
    }
    
    @Override
    public Complex conjugate() {
        return null;
    }
    
    @Override
    public Complex negate() {
        return new PolarComplex(magnitude.negate(), phase);
    }
    
    @Override
    public boolean isZero() {
        return magnitude.isZero();
    }
    
    @Override
    public @NotNullable Complex abs() {
        return  new PolarComplex(magnitude.abs(), phase);
    }
    
    @Override
    public @NotNullable Complex invert() {
        return new PolarComplex(magnitude.invert(), phase.negate());
    }
    
    @Override
    public @NotNullable Complex over(@NotNullable Complex other) {
        return new PolarComplex(magnitude.over(other.magnitude()), phase.minus(other.phase()));
    }
    
    @Override
    public @NotNullable Complex times(@NotNullable Complex other) {
        return new PolarComplex(magnitude.times(other.magnitude()), phase.plus(other.phase()));
    }
    
    @Override
    public boolean isReal() {
        return phase.isZero();
    }
    
    @Override
    public boolean isImaginary() {
        return !phase.isZero();
    }
    
    @Override
    public Rational real() {
        return magnitude.times(phase.cos());
    }
    
    @Override
    public Rational imaginary() {
        return magnitude.times(phase.sin());
    }
    
    @Override
    public boolean isOne() {
        return magnitude.isOne() && phase.isZero();
    }
    
    @Override
    public boolean isImaginaryOne() {
        return magnitude.isOne() && phase.equals(I.phase());
    }
    

}
