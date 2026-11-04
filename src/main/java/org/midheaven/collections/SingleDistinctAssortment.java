package org.midheaven.collections;

import org.midheaven.lang.Nullable;
import org.midheaven.lang.ValueClass;
import org.midheaven.math.Int;

import java.util.Objects;
import java.util.Set;
import java.util.function.IntFunction;


@ValueClass
final class SingleDistinctAssortment<T> extends AbstractDistinctAssortment<T>{
    
    final T element;
    
    SingleDistinctAssortment(@Nullable T element){
        this.element = element;
    }
    
    @Override
    public String toString(){
        return "{" + element + "}";
    }
    
    @Override
    public boolean contains(Object candidate) {
        return Objects.equals(element, candidate);
    }
    
    @Override
    public DistinctAssortment<T> toUnmodifiable() {
        return this;
    }
    
    @Override
    public Set<T> toCollection() {
        return Set.of(element);
    }
    
    @Override
    public Enumerator<T> enumerator() {
        return Enumerator.single(element);
    }
    
    @Override
    public Int count() {
        return Int.ONE;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    public Object[] toArray(){
        return new Object[]{element};
    }
    
    public T[] toArray(T[] templateArray){
        var array = EnumerableSupport.correctLengthArray(templateArray, () -> 1);
        array[0] = element;
        return array;
    }
    
    public T[] toArray(IntFunction<T[]> generator){
        var array = generator.apply(1);
        array[0] = element;
        return array;
    }
}
