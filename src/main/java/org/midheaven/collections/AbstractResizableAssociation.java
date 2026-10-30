package org.midheaven.collections;

import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class AbstractResizableAssociation<K,V> extends AbstractBaseAssociation<K,V> implements ResizableAssociation<K,V> {
    
    protected AbstractResizableAssociation(){}
    
    @Override
    public boolean containsKey(Object key) {
        return false;
    }
    
    @Override
    public boolean containsValue(Object value) {
        return false;
    }
    
    @Override
    public Association<K, V> union(Association<K, V> other, BiFunction<V, V, V> valueSelector) {
        return null;
    }
    
    @Override
    public Association<K, V> intersection(Association<K, V> other, BiFunction<V, V, V> valueSelector) {
        return null;
    }
    
    @Override
    public V computeValueIfAbsent(K key, Function<K, V> computation) {
        return null;
    }
    
    @Override
    public DistinctAssortment<K> keys() {
        return null;
    }
    
    @Override
    public Assortment<V> values() {
        return null;
    }
    
    @Override
    public Maybe<V> getValue(Object key) {
        return null;
    }
    
    @Override
    public boolean contains(Entry<K, V> candidate) {
        return false;
    }
    
    @Override
    public Enumerator<Entry<K, V>> enumerator() {
        return null;
    }
    
    @Override
    public Int count() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
}
