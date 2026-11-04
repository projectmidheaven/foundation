package org.midheaven.collections;

import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

class ReadonlyMapAssociation<K, V> extends AbstractBaseAssociation<K,V> {

    protected final Map<K, V> original;

    ReadonlyMapAssociation(Map<K,V> original){
        this.original = original;
    }
    
    @Override
    public Association<K, V> toUnmodifiable() {
        return this;
    }
    
    @Override
    public boolean containsKey(Object key) {
        return original.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return original.containsValue(value);
    }


    @Override
    public DistinctAssortment<K> keys() {
        return new ResizableSetAssortment<>(this.original.keySet());
    }

    @Override
    public Assortment<V> values() {
        return new ReadOnlyCollectionAssortment<>(this.original.values());
    }

    @Override
    public Maybe<V> getValue(Object key) {
        return Maybe.of(this.original.get(key));
    }

    @Override
    public Enumerator<Entry<K, V>> enumerator() {
        return Enumerator.fromIterator(this.iterator(), this.count());
    }
    
    @Override
    public Set<Entry<K, V>> toCollection() {
        return original.entrySet().stream().map(Entry::from).collect(Collectors.toUnmodifiableSet());
    }

    @Override
    public Int count() {
        return Int.of(original.size());
    }


    @Override
    public boolean isEmpty() {
        return original.isEmpty();
    }

    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new Iterator<>() {
            Iterator<Map.Entry<K, V>> iterator = original.entrySet().iterator();
            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public Entry<K, V> next() {
                return Entry.from(iterator.next());
            }
        };
    }
}
