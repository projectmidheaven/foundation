package org.midheaven.collections;

import org.midheaven.math.Int;

class UnmodifiableDistinctAssortmentDecorator<T> implements DistinctAssortment<T> {
    
    private final DistinctAssortment<T> original;
    
    UnmodifiableDistinctAssortmentDecorator(DistinctAssortment<T> original){
        this.original = original;
    }
    
    @Override
    public DistinctAssortment<T> toUnmodifiable() {
        return this;
    }
    
    @Override
    public boolean contains(T candidate) {
        return original.contains(candidate);
    }
    
    @Override
    public Enumerator<T> enumerator() {
        return original.enumerator();
    }
    
    @Override
    public Int count() {
        return original.count();
    }
    
    @Override
    public boolean isEmpty() {
        return original.isEmpty();
    }
}
