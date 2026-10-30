package org.midheaven.collections;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

abstract class AbstractBaseAssociation<K,V> implements Association<K, V> {
    
    @Override
    public final boolean equals(Object other){
        return other instanceof Association that
                   && AssortmentSupport.equals(this, that);
    }
    
    @Override
    public int hashCode (){
        return this.count().hashCode();
    }
    
    @Override
    public String toString (){
        return AssortmentSupport.toString(this, '{', '}');
    }
    
    @Override
    public V computeValueIfAbsent(K key, Function<K, V> computation) {
        return this.getValue(key).orElseGet(() -> computation.apply(key));
    }
    
    @Override
    public boolean contains(Entry<K, V> candidate) {
        if (!this.containsKey(candidate.key())){
            return false;
        }
        var value = candidate.value();
        return value == null
                   ? this.getValue(candidate.key()).isAbsent()
                   : value.equals(this.getValue(candidate.key()).orNull());
    }
    
    @Override
    public Set<Entry<K, V>> toCollection() {
        var set = new HashSet<Entry<K, V>>();
        
        var it = enumerator();
        while(it.moveNext()){
            set.add(it.current());
        }
       
        return Collections.unmodifiableSet(set);
    }
    
    @Override
    public Association<K, V> union(Association<K, V> other, BiFunction<V, V, V> valueSelector) {
        Map<K,V> union = new HashMap<>();
        
        for (var entry : this ){
            union.put(entry.key(), entry.value());
        }
        
        for (var entry : other){
            if (!union.containsKey(entry.key())){
                union.put(entry.key(), entry.value());
            } else {
                union.put(entry.key(), valueSelector.apply(union.get(entry.key()), entry.value()));
            }
        }
        
        return new ReadonlyMapAssociation<>(union);
    }
    
    @Override
    public Association<K, V> intersection(Association<K, V> other, BiFunction<V, V, V> valueSelector) {
        Map<K,V> union = new HashMap<>();
        
        for (var entry : other){
            if (this.containsKey(entry.key())){
                union.put(entry.key(), valueSelector.apply(this.getValue(entry.key()).orNull(), entry.value()));
            }
        }
        
        return new ReadonlyMapAssociation<>(union);
    }
}

