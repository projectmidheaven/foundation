package org.midheaven.math;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

/**
 * Represents Complex Arithmetic.
 */
final class ComplexArithmetic implements Arithmetic<Complex, Complex>{

    static final Arithmetic<Complex, Complex> INSTANCE = new ComplexArithmetic();

    @Override
    public Complex zero() {
        return Complex.ZERO;
    }

    @Override
    public Complex sum(Complex a, Complex b) {
        return a.plus(b);
    }

    @Override
    public Complex over(Complex a, long b) {
        return a.over(Complex.of(b,0));
    }

    @Override
    public ArithmeticAccumulatorCollector<Complex, Complex> sumCollector(){
        return new ArithmeticAccumulatorCollector<>(new ComplexSumArithmeticAccumulator((total, count) -> total));
    }

    @Override
    public ArithmeticAccumulatorCollector<Complex, Complex> averageCollector(){
        return new ArithmeticAccumulatorCollector<>(new ComplexSumArithmeticAccumulator((total, count) -> total.over(Complex.of(count,0))));
    }
}

final class ComplexSumArithmeticAccumulator implements ArithmeticAccumulator<Complex, Complex>{

    private final BiFunction<Complex, Long, Complex> finisher;
    List<Rational> reals = new ArrayList<>();
    List<Rational> imaginaries = new ArrayList<>();
    long count;

    ComplexSumArithmeticAccumulator(BiFunction<Complex, Long, Complex> finisher){
        this.finisher = finisher;
    }

    @Override
    public ArithmeticAccumulator<Complex, Complex> newInstance() {
        return new ComplexSumArithmeticAccumulator(finisher);
    }

    @Override
    public void accumulate(Complex value) {
        this.count++;
        reals.add(value.real());
        imaginaries.add(value.imaginary());
    }

    @Override
    public ArithmeticAccumulator<Complex, Complex> combine(ArithmeticAccumulator<Complex, Complex> other) {
        if (other instanceof ComplexSumArithmeticAccumulator that){
            var c = new ComplexSumArithmeticAccumulator(finisher);
            c.count = this.count + that.count;
            c.reals = new ArrayList<>(this.reals.size() + that.reals.size());
            c.reals.addAll(this.reals);
            c.reals.addAll(that.reals);
            
            c.imaginaries = new ArrayList<>(this.imaginaries.size() + that.imaginaries.size());
            c.imaginaries.addAll(this.imaginaries);
            c.imaginaries.addAll(that.imaginaries);
        }
        throw new ClassCastException();
    }

    @Override
    public Complex result() {
        var real = reals.stream().collect(Rational.arithmetic().sumCollector());
        var img = imaginaries.stream().collect(Rational.arithmetic().sumCollector());
        
        return finisher.apply(Complex.of(real, img), count);
    }
}
