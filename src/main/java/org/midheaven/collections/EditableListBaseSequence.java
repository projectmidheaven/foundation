package org.midheaven.collections;

import org.midheaven.lang.Maybe;
import org.midheaven.math.Int;

import java.util.List;

/**
 * Wrapper for Editable Sequence List.
 */
class EditableListBaseSequence<T>  extends ReadOnlyListBaseSequence<T> implements EditableSequence<T> {

	EditableListBaseSequence(List<T> original){
		super (original);
	}
	
	@Override
	public Sequence<T> toUnmodifiable() {
		return new UnmodifiableSequenceDecorator<>(this);
	}
	
	@Override
	public Maybe<T> setAt(Int index, T element) {
		if (index.isNegative() || index.isGreaterThan(this.count().minus(1))){
			throw new IndexOutOfBoundsException();
		}
		return Maybe.of((T)original.set(index.toInt(), element));
	}

	@Override
	public EditableSequence<T> subSequence(int fromIndex, int toIndex) {
		return new EditableListBaseSequence<T>(original.subList(fromIndex, toIndex));
	}

	public EditableSequence<T> reversed() {
		return new EditableListBaseSequence<T>(original.reversed());
	}
	
}
