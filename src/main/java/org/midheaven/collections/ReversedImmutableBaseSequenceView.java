package org.midheaven.collections;

import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class ReversedImmutableBaseSequenceView<T> extends AbstractBaseSequence<T> {

	Sequence<T> original;

	public ReversedImmutableBaseSequenceView(Sequence<T> original) {
		this.original = original;
	}

	@Override
	public Enumerator<T> enumerator() {
		return Enumerator.fromIterator(this.iterator(), original.count());
	}

	protected Int reverseIndex(Int index){
		return this.count().minus(index).minus(1);
	}
	
	@Override
	public Sequence<T> toUnmodifiable() {
		return this;
	}
	
	@Override
	public Maybe<T> getAt(Int index) {
		return original.getAt(reverseIndex(index));
	}

	@Override
	public Int indexOf(Object o) {
		return lastIndexOf(o);
	}

	@Override
	public Int lastIndexOf(Object o) {
		return indexOf(o);
	}

	@Override
	public Maybe<T> first() {
		return original.last();
	}

	@Override
	public Maybe<T> last() {
		return original.first();
	}

	@Override
	public boolean contains(T candidate) {
		return original.contains(candidate);
	}

	@Override
	public Int count() {
		return original.count();
	}

	@Override
	public boolean isEmpty() {
		return original.isEmpty();
	}

	@Override
	public Iterator<T> iterator() {
		return original.reverseIterator();
	}
    
    @Override
	public Sequence<T> reversed() {
		return original;
	}

	@Override
	public Iterator<T> reverseIterator() {
		return original.iterator();
	}

	@Override
	public List<T> toCollection() {
		return Collections.unmodifiableList(original.toCollection().reversed());
	}

}
