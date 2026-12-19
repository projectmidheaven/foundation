package org.midheaven.collections;

import org.midheaven.lang.Nullable;

import java.util.Collections;
import java.util.Iterator;

@SuppressWarnings("rawtypes")
/**
 * Represents Empty Enumerable.
 */
final class EmptyEnumerable<T> implements Enumerable<T> {

    private static final EmptyEnumerable ME = new EmptyEnumerable();

    @SuppressWarnings("unchecked")
    static <S> Enumerable<S> instance(){
        return ME;
    }

    @Override
    public Enumerator<T> enumerator() {
        return Enumerator.empty();
    }

    @Override
    public Iterator<T> iterator() {
        return Collections.emptyIterator();
    }
    
    /**
     * Performs concat.
     * @param other the other value
     * @return the result of concat
     */
    public Enumerable<T> concat(Enumerable<T> other) {
        return other;
    }
    
    /**
     * Performs concat.
     * @param element the element to concat. can be null
     * @return the result of concat
     */
    public Enumerable<T> concatElement(@Nullable T element) {
        return Enumerable.single(element);
    }
}
