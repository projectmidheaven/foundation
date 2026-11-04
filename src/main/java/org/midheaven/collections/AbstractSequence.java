package org.midheaven.collections;


import org.midheaven.lang.Check;
import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.Objects;

public abstract class AbstractSequence<T> extends AbstractBaseSequence<T>{
    
    protected AbstractSequence(){}
    
    @Override
    public Enumerator<T> enumerator() {
        return Enumerable.iterate(0, i -> i + 1).limit(size())
                   .flatMap(index -> getAt(index).enumerable())
                   .enumerator();
    }
    
    
    @Override
    public Sequence<T> toUnmodifiable() {
        return new UnmodifiableSequenceDecorator<>(this);
    }
    
    @Override
    public final Int count() {
        return Int.of(size());
    }
    
    protected abstract int size();
    
    @Override
    public boolean isEmpty() {
        return size() == 0;
    }
    
    public abstract Maybe<T> getAt(int index);
    
    public final Maybe<T> getAt(Int index) {
        Check.argumentIsNotNull(index);
        return getAt(index.toInt());
    }
    
    @Override
    public Int indexOf(Object o) {
        for (int i = 0; i < size(); i++){
            var item = getAt(i);
            if (Objects.equals(item, o)){
                return Int.of(i);
            }
        }
        return Int.NEGATIVE_ONE;
    }
}
