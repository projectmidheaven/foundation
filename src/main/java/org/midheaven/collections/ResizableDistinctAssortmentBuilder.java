package org.midheaven.collections;

import java.util.Arrays;
import java.util.Set;

/**
 * Builder for Resizable Distinct Assortment instances.
 */
public class ResizableDistinctAssortmentBuilder {
    
    private final DistinctAssortmentBuilder parent;
    
    public ResizableDistinctAssortmentBuilder(DistinctAssortmentBuilder parent) {
        this.parent = parent;
    }
    
    /**
     * Returns an empty instance.
     * @return the result of empty
     */
    public <T> ResizableDistinctAssortment<T> empty() {
        return new ResizableSetAssortment<>(parent.baseSet());
    }

    /**
     * Creates an instance from the provided value.
     * @param values the values value
     * @return the result of of
     */
    @SafeVarargs
    /**
     * Creates an instance from the provided value.
     * @param values the values value
     * @return the result of of
     */
    public final <T> ResizableDistinctAssortment<T> of(T... values) {
        return from(Arrays.asList(values));
    }

    /**
     * Creates an instance from the provided source.
     * @param origin the origin value
     * @return the result of from
     */
    public <T> ResizableDistinctAssortment<T> from(Iterable<? extends T> origin) {
        if (!origin.iterator().hasNext() ) {
            return empty();
        }

        return AssortmentSupport.<T, Set<T>, ResizableDistinctAssortment<T>>from(
                origin,
                parent::baseSet,
                ResizableSetAssortment::new
        );
    }
}
