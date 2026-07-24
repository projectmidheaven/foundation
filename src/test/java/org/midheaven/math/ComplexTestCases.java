package org.midheaven.math;

import org.junit.jupiter.api.Test;
import org.midheaven.collections.Enumerable;
import org.midheaven.collections.Sequence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ComplexTestCases {

    @Test
    public void hashCodesAreTheSame(){
        var a = Complex.of(3, 4);
        
        assertEquals(Rational.of(5), a.magnitude());
        var b = Complex.polar(Rational.of(5), Angle.fromRetangle(Rational.of(3), Rational.of(4)));
        
        assertEquals(a,b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(a.magnitude(),b.magnitude());
        assertEquals(a.phase(),b.phase());
    }
    
    @Test
    public void sumIsCorrect(){
        var a = Complex.of(3, 4);
        var b = Complex.of(6, 8);
        
        assertEquals(a, a.plus(Complex.ZERO));
        assertEquals(a, Complex.ZERO.plus(a));
        assertEquals(b, b.plus(Complex.ZERO));
        assertEquals(b, Complex.ZERO.plus(b));
        assertEquals(Complex.of(9, 12), a.plus(b));
    }

    @Test
    public void subtractionIsCorrect(){
        var a = Complex.of(3, 4);
        var b = Complex.of(6, 8);
        
        assertEquals(a, a.minus(Complex.ZERO));
        assertEquals(a.negate(), Complex.ZERO.minus(a));
        assertEquals(b, b.minus(Complex.ZERO));
        assertEquals(b.negate(), Complex.ZERO.minus(b));
        assertEquals(Complex.of(-3, -4), a.minus(b));
    }

    @Test
    public void multiplicationIsCorrect(){
        var a = Complex.of(3, 4);
        var b = Complex.of(6, 8);

        assertEquals(Complex.ZERO, a.times(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.times(a));
        assertEquals(Complex.ZERO, b.times(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.times(b));
        assertEquals(Complex.of(-14, 48), a.times(b));
        assertEquals(Complex.of(-14, 48), b.times(a));

        var c = Complex.polar(Rational.of(2), Angle.ofDegrees(30));
        var d = Complex.polar(Rational.of(3), Angle.ofDegrees(40));

        assertEquals(Complex.ZERO, c.times(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.times(c));
        assertEquals(Complex.ZERO, d.times(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.times(d));
        assertEquals(Complex.polar(Rational.of(6), Angle.ofDegrees(70)), c.times(d));
        assertEquals(Complex.polar(Rational.of(6), Angle.ofDegrees(70)), d.times(c));

        var r = Complex.of(Rational.of(2990381056766579L, 2500000000000000L), Rational.of(6205127018922193L, 625000000000000L));
        assertEquals(r, a.times(c));
        var p = Complex.polar(Rational.of(10), Angle.ofDegrees(
            Rational.parse("8313010235415597812619").over(Rational.parse("100000000000000000000"))
        ));
        
        assertEquals(p, c.times(a));
        
    }
    
    @Test
    public void inversionIsCorrect(){
        var a = Complex.of(3, 4);
        assertEquals(Complex.of(Rational.of(3,25),Rational.of(-4,25)), a.invert());
        var b = Complex.polar(Rational.of(5), Angle.ofDegrees(45));
        assertEquals(Complex.polar(Rational.of(1,5),Angle.ofDegrees(-45)), b.invert());
        
        assertTrue(b.times(b.invert()).isOne());
        assertTrue(a.times(a.invert()).isOne());
    }

    @Test
    public void divisionIsCorrect(){
        var a = Complex.of(3, 4);
        var b = Complex.of(6, 8);
        
        assertThrows(ArithmeticException.class, () -> a.over(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.over(a));
        assertThrows(ArithmeticException.class, () -> b.over(Complex.ZERO));
        assertEquals(Complex.ZERO, Complex.ZERO.over(b));
        assertEquals(Complex.of(2, 0).invert(), a.over(b));
        assertEquals(Complex.of(2, 0), b.over(a));
    }
    

    @Test
    public void enumerableSum(){
        var ComplexEnumerable = Enumerable.iterate(Complex.of(1,1), it -> it.plus(Complex.of(1,1)))
                .limit(10)
                .with(Complex.arithmetic());

        assertEquals(Complex.of(55,55),  ComplexEnumerable.sum());
        assertEquals(Complex.of(Rational.of(11,2),Rational.of(11,2)),  ComplexEnumerable.average());

    }

    @Test
    public void enumerableAllComplexSum(){
        var ComplexSequence = Sequence.builder().of(1,2,3,4,5,6,7)
                                  .map(it -> Complex.of(it, 1))
                                  .with(Complex.arithmetic());

        var sum = ComplexSequence.sum();

        var avg = ComplexSequence.average();

        assertEquals(sum.over(Complex.of(7,0)) , avg);

        assertEquals (sum, Sequence.builder().of(1,2,3,4,5,6,7).map(it -> Complex.of(it, 1)).reduce(Complex.ZERO, Complex::plus));
        assertEquals (sum, Sequence.builder().of(1,2,3,4,5,6,7).map(it -> Complex.of(it, 1)).reduce(Complex::plus).orNull());
 }

 
}
