package org.midheaven.collections;

import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.ArrayList;
import java.util.List;


final class ComposedSequence<T> implements Sequence<T> {
    
    static <X> Sequence<X> compose(Sequence<X> a , Sequence<X> b){
        if (a.isEmpty()){
            return b.isEmpty() ? EmptyBaseSequence.instance() : b;
        } else if (b.isEmpty()){
            return a;
        }
        return new ComposedSequence<>(a, b);
    }
    
    private final List<Sequence<T>> sequences = new ArrayList<>(2);
    private final Int count;
    
    private ComposedSequence(Sequence<T> a, Sequence<T> b) {
        sequences.add(a);
        sequences.add(b);
        count = a.count().plus(b.count());
    }
    
    @Override
    public Enumerator<T> enumerator() {
        return new ComposedEnumerator<>(sequences);
    }
    
    @Override
    public Sequence<T> toUnmodifiable() {
        return this;
    }
    
    @Override
    public Int count() {
        return count;
    }
    
    @Override
    public Int indexOf(Object o) {
        Int previous = Int.ZERO;
        for (int i = 0 ; i < sequences.size(); i++){
            var sequence = sequences.get(i);
            var index = sequence.indexOf(o);
            if (index.isPositive()){
                return index.plus(previous);
            } else {
                previous = previous.plus(sequence.count());
            }
        }
        return Int.NEGATIVE_ONE;
    }
    
    @Override
    public Maybe<T> first() {
        return sequences.getFirst().first();
    }
    
    @Override
    public Maybe<T> last() {
        return this.sequences.getLast().last();
    }
    
    @Override
    public boolean isEmpty() {
       return count.isZero();
    }
    
    @Override
    public boolean any() {
        return !count.isZero();
    }
    

}
