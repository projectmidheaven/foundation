package org.midheaven.collections;

import org.midheaven.math.Int;

import java.util.function.BiFunction;

public abstract class AbstractAssociation<K,V> extends AbstractBaseAssociation<K,V> {
    
    protected AbstractAssociation(){}
    
    @Override
    public boolean containsKey(Object key) {
        return keys().contains((K)key);
    }
    
    @Override
    public boolean containsValue(Object value) {
        return values().contains((V)value);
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
    public Assortment<V> values() {
        return keys().flatMap(k -> getValue(k).enumerable()).toSequence();
    }
    
    @Override
    public Enumerator<Entry<K, V>> enumerator() {
        return keys().map(k -> Entry.entry(k, getValue(k).orNull())).enumerator();
    }
    
    @Override
    public Int count() {
        return keys().count();
    }
    
    @Override
    public boolean isEmpty() {
        return keys().isEmpty();
    }
}
