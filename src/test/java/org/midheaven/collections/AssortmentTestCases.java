package org.midheaven.collections;

import org.junit.jupiter.api.Test;
import org.midheaven.lang.Maybe;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AssortmentTestCases {
	
	@Test
	public void transformationsAreOfSameType() {
		Sequence<Integer> sequence = Sequence.builder().of(1);
		DistinctAssortment<Integer> set = DistinctAssortment.builder().of(1);
		Association<String, Integer> map = Association.builder().ofEntries(Association.Entry.entry("a", 1));
		
		record Transformation<T, A extends Enumerable<T>>(String name, Class<A> type, A items) {
		}
		
		var all = List.of(
			new Transformation<>("filter", Enumerable.class, ((Assortment<Integer>) sequence).filter(it -> it == 1)),
			new Transformation<>("filter", Sequence.class, sequence.filter(it -> it == 1)),
			new Transformation<>("filter", DistinctAssortment.class, set.filter(it -> it == 1)),
			new Transformation<>("filter", Enumerable.class, map.filter(it -> true)),
			new Transformation<>("map", Enumerable.class, ((Assortment<Integer>) sequence).map(it -> it == 1)),
			new Transformation<>("map", Sequence.class, sequence.map(it -> it == 1)),
			new Transformation<>("map", DistinctAssortment.class, set.map(it -> it == 1)),
			new Transformation<>("map", Enumerable.class, map.map(it -> null))
		);
		
		for (var it : all) {
			assertInstanceOf(it.type, it.items, it.name + " is not of correct type. Expected " + it.type);
		}
		
	}
	
	@Test
	public void reversed_of_reverse_is_itself() {
		Sequence<Integer> sequence = Sequence.builder().of(1);
		
		assertSame(sequence, sequence.reversed().reversed());
		
	}
	
	@Test
	public void build_empty_sequence() {
		Sequence<Integer> sequence = Sequence.builder().empty();
		
		assertEquals(0L, sequence.count().toLong());
		assertTrue(sequence.getAt(0).isAbsent());
		
		assertTrue(sequence.isEmpty());
		assertFalse(sequence.contains(2));
		assertFalse(sequence.contains(4));
	}
	
	@Test
	public void build_immutable_sequence() {
		Sequence<Integer> sequence = Sequence.builder().of(1, 2, 3);
		
		assertEquals(3L, sequence.count().toLong());
		assertEquals(2, sequence.getAt(1).orElse(-1));
		
		assertFalse(sequence.isEmpty());
		assertTrue(sequence.contains(2));
		assertFalse(sequence.contains(4));
		
		assertFalse(sequence instanceof EditableSequence<Integer>);
		assertFalse(sequence instanceof ResizableSequence<Integer>);
	}
	
	@Test
	public void build_immutable_subsequence() {
		Sequence<Integer> sequence = Sequence.builder().of(1, 2, 3, 4, 5);
		
		assertEquals(5L, sequence.count().toLong());
		
		var subSequence = sequence.subSequence(1, 3);
		
		assertEquals(3, subSequence.count().toLong());
		assertEquals(2, subSequence.first().orElse(-1));
		assertEquals(4, subSequence.last().orElse(-1));
		assertEquals(2, subSequence.getAt(0).orElse(-1));
		assertEquals(3, subSequence.getAt(1).orElse(-1));
		assertEquals(4, subSequence.getAt(2).orElse(-1));
		assertTrue(subSequence.getAt(3).isAbsent());
		
		var iterator = subSequence.iterator();
		
		assertNotNull(iterator);
		var subList = toList(iterator);
		
		assertEquals(3, subList.size());
		assertEquals(2, subList.getFirst());
		assertEquals(4, subList.getLast());
		assertEquals(2, subList.get(0));
		assertEquals(3, subList.get(1));
		assertEquals(4, subList.get(2));
		
		var reverseSubSequence = subSequence.reversed();
		
		var reverseIterator = reverseSubSequence.iterator();
		assertNotNull(reverseIterator);
		
		subList = toList(reverseIterator);
		
		assertEquals(3, reverseSubSequence.count().toLong());
		assertEquals(4, reverseSubSequence.first().orElse(-1));
		assertEquals(2, reverseSubSequence.last().orElse(-1));
		assertEquals(4, reverseSubSequence.getAt(0).orElse(-1));
		assertEquals(3, reverseSubSequence.getAt(1).orElse(-1));
		assertEquals(2, reverseSubSequence.getAt(2).orElse(-1));
		assertTrue(subSequence.getAt(3).isAbsent());
		
	}
	
	private <T> List<T> toList(Iterator<T> iterator) {
		var list = new LinkedList<T>();
		
		while (iterator.hasNext()) {
			list.add(iterator.next());
		}
		
		return list;
	}
	
	@Test
	public void build_editable_sequence() {
		EditableSequence<Integer> sequence = Sequence.builder().editable().of(1, 2, 3);
		
		assertEquals(3L, sequence.count().toLong());
		assertEquals(2, sequence.getAt(1).orElse(-1));
		
		assertFalse(sequence.isEmpty());
		assertTrue(sequence.contains(2));
		assertFalse(sequence.contains(4));
		
		assertFalse(sequence instanceof ResizableSequence<Integer>);
		
		var reverseSequence = sequence.reversed();
		
		var reverseIterator = reverseSequence.iterator();
		assertNotNull(reverseIterator);
		
		assertEquals(sequence.count().toLong(), reverseSequence.count().toLong());
		assertEquals(3, reverseSequence.first().orElse(-1));
		assertEquals(1, reverseSequence.last().orElse(-1));
		assertEquals(3, reverseSequence.getAt(0).orElse(-1));
		assertEquals(2, reverseSequence.getAt(1).orElse(-1));
		assertEquals(1, reverseSequence.getAt(2).orElse(-1));
		
		
		sequence.setAt(1, 4); // change 2 to 4
		
		assertFalse(sequence.contains(2));
		assertTrue(sequence.contains(4));
		
		reverseSequence.setAt(0, 5);
		
		assertTrue(sequence.contains(5));
		assertEquals(5, sequence.last().orElse(-1));
		
		assertSame(sequence, reverseSequence.reversed());
	}
	
	@Test
	public void build_editable_zero_size_empty_sequence() {
		EditableSequence<Integer> sequence = Sequence.builder().editable().empty();
		
		assertEquals(0, sequence.count().toLong());
		assertFalse(sequence.getAt(1).isPresent());
		
		assertTrue(sequence.isEmpty());
		assertFalse(sequence.contains(2));
		assertFalse(sequence.contains(4));
		
		assertFalse(sequence instanceof ResizableSequence<Integer>);
		
		
		assertThrows(IndexOutOfBoundsException.class, () -> sequence.setAt(1, 4)); // change 2 to 4
		
	}
	
	@Test
	public void build_editable_non_zero_size_empty_sequence() {
		EditableSequence<Integer> sequence = Sequence.builder().withSize(3).editable().empty();
		
		assertEquals(3, sequence.count().toLong());
		assertFalse(sequence.getAt(1).isPresent());
		
		assertFalse(sequence.isEmpty());
		assertFalse(sequence.contains(2));
		assertFalse(sequence.contains(4));
		
		assertFalse(sequence instanceof ResizableSequence<Integer>);
		
		sequence.setAt(1, 4); // set position 1 to 4
		
		assertTrue(sequence.contains(4));
	}
	
	@Test
	public void build_resizable_sequence() {
		ResizableSequence<Integer> sequence = Sequence.builder().resizable().of(1, 2, 3);
		
		assertEquals(3L, sequence.count().toLong());
		assertEquals(2, sequence.getAt(1).orElse(-1));
		
		assertFalse(sequence.isEmpty());
		assertTrue(sequence.contains(2));
		assertFalse(sequence.contains(4));
		
		sequence.setAt(1, 4); // change 2 to 4
		
		assertFalse(sequence.contains(2));
		assertTrue(sequence.contains(4));
		
		sequence.add(5);
		
		assertEquals(4L, sequence.count().toLong());
		
	}
	
	@Test
	public void filter_sequence() {
		Sequence<Integer> sequence = Sequence.builder().of(1, 2, 3, 4, 5, 6, 7);
		
		var filter = sequence.filter(it -> it % 2 == 0);
		
		assertFalse(filter.isEmpty());
		assertEquals(3L, filter.count().toLong());
		
		assertTrue(filter.contains(2));
		assertTrue(filter.contains(4));
		assertEquals(4, filter.getAt(1).orElse(-1));
		
		filter = filter.reversed();
		assertFalse(filter.isEmpty());
		assertEquals(3L, filter.count().toLong());
		
		assertTrue(filter.contains(2));
		assertTrue(filter.contains(4));
		assertEquals(4, filter.getAt(1).orElse(-1));
		
	}
	
	@Test
	public void joinStringsFromInts() {
		assertEquals("1,2,3", Sequence.builder().of(1, 2, 3).map(Object::toString).collect(Collectors.joining(",")));
	}
	
	@Test
	public void equalityOfDistinctAssortmentVariants() {
		var all = List.of(
			DistinctAssortment.builder().of(1, 1),
			DistinctAssortment.builder().of(1),
			DistinctAssortment.builder().of(new Integer[]{1}),
			DistinctAssortment.builder().from(Arrays.asList(1)),
			DistinctAssortment.builder().from(Arrays.asList(1)).map(it -> it),
			DistinctAssortment.builder().from(Arrays.asList(1)).filter(it -> true),
			DistinctAssortment.builder().from(Arrays.asList(1)).ofType(Integer.class),
			DistinctAssortment.builder().from(Arrays.asList(1)).cast(Integer.class),
			DistinctAssortment.builder().from(Arrays.asList(1)).sorted(Comparator.naturalOrder())
		);
		
		for (int i = 0; i < all.size(); i++) {
			for (int j = 0; j < all.size(); j++) {
				assertEquals(all.get(i), all.get(j), "DistinctAssortment at " + i + " is not equals to DistinctAssortment at " + j);
			}
		}
		
	}
	
	@Test
	public void equalityOfSequenceVariants() {
		var all = List.of(
			Sequence.builder().of(1),
			Sequence.builder().of(new Integer[]{1}),
			Sequence.builder().from(Arrays.asList(1)),
			Sequence.builder().from(Arrays.asList(1)).map(it -> it),
			Sequence.builder().from(Arrays.asList(1)).filter(it -> true),
			Sequence.builder().from(Arrays.asList(1)).ofType(Integer.class),
			Sequence.builder().from(Arrays.asList(1)).cast(Integer.class),
			Sequence.builder().from(Arrays.asList(1)).sorted(Comparator.naturalOrder()),
			Sequence.builder().from(Arrays.asList(1)).reversed(),
			Array.of(1)
		);
		
		for (int i = 0; i < all.size(); i++) {
			for (int j = 0; j < all.size(); j++) {
				assertEquals(all.get(i), all.get(j), "Sequence at " + i + " is not equals to Sequence at " + j);
			}
		}
		
	}
	
	@Test
	public void equalityOfAssociationVariants() {
		var all = List.of(
			Association.builder().of("a", 1),
			Association.builder().ofEntries(Association.Entry.entry("a", 1)),
			Association.builder().from(Collections.singletonMap("a", 1)),
			Association.builder().of("a", 1).map(it -> it)
				.associate(Association.Entry::key, Association.Entry::value)
				.toAssociation(),
			Association.builder().of("a", 1).filter(it -> true)
				.associate(Association.Entry::key, Association.Entry::value)
				.toAssociation()
		);
		
		for (int i = 0; i < all.size(); i++) {
			for (int j = 0; j < all.size(); j++) {
				assertEquals(all.get(i), all.get(j), "Association at " + i + " is not equals to Association at " + j);
			}
		}
		
	}
	
	@Test
	public void toArray() {
		Integer[] expected = {1, 2, 3};
		
		var assortments = Array.of(
			Sequence.builder().of(1, 2, 3),
			Array.of(1, 2, 3),
			DistinctAssortment.builder().of(1, 3, 2)
		);
		
		for (var assortment : assortments) {
			assertArrayEquals(expected, assortment.toArray());
			assertArrayEquals(expected, assortment.toArray(new Integer[3]));
			assertArrayEquals(expected, assortment.toArray(new Integer[0]));
			assertArrayEquals(expected, assortment.toArray(Integer[]::new));
			
			var collection = assortment.toCollection();
			
			assertArrayEquals(expected, collection.toArray());
			assertArrayEquals(expected, collection.toArray(new Integer[3]));
			assertArrayEquals(expected, collection.toArray(new Integer[0]));
			assertArrayEquals(expected, collection.toArray(Integer[]::new));
			
		}
		
		var infinite = Enumerable.iterate(1, i -> i + 1);
		assertThrows(InfiniteEnumerableException.class, infinite::toArray);
		
		var unknownInfinite = Enumerable.iterate(1, i -> i + 1).filter(it -> it % 2 == 0);
		assertThrows(InfiniteEnumerableException.class, unknownInfinite::toArray);
		
		var unknownFinite = Enumerable.iterate(1, i -> i + 1).limit(10).filter(it -> it % 2 == 0);
		assertArrayEquals(new Integer[]{2, 4, 6, 8, 10}, unknownFinite.toArray());
		
		Integer[] expectedSingle = {1};
		var single = Array.of(
			Sequence.builder().of(1),
			Array.of(1),
			Sequence.builder().withSize(1).repeat(1),
			DistinctAssortment.builder().of(1),
			Sequence.builder().of(0, 0, 1, 0, 0).subSequence(2, 2)
		);
		
		for (var assortment : single) {
			assertArrayEquals(expectedSingle, assortment.toArray());
		}
	}
	
	@Test
	public void arrayOfPrimitiveIsNotAllowed() {
		
		assertThrows(IllegalArgumentException.class, () -> Array.newArray(Integer.TYPE, 0));
		
	}
	
	@Test
	public void repeatedArrayOfNull() {
		
		Array<String> array = Array.repeat(null, 3);
		
		assertNotNull(array);
		assertTrue(array.getAt(0).isAbsent());
		assertTrue(array.contains(null));
	}
	
	@Test
	public void editableSequenceChangesWhenSet() {
		var all = List.<EditableSequence<Integer>>of(
			Array.of(1, 2, 3),
			Array.repeat(1, 3),
			Sequence.builder().editable().of(1, 2, 3),
			Sequence.builder().editable().of(0, 0, 1, 2, 3, 0, 0, 0).subSequence(2, 4)
		);
		
		for (var sequence : all) {
			assertEquals(1, sequence.setAt(0, 4).orElseThrow());
			sequence.setAt(1, 5);
			sequence.setAt(2, 6);
			
			assertEquals(4, sequence.getAt(0).orElseThrow());
			assertEquals(5, sequence.getAt(1).orElseThrow());
			assertEquals(6, sequence.getAt(2).orElseThrow());
			
			
			sequence.setFirst(7);
			sequence.setLast(8);
			
			assertEquals(7, sequence.first().orElseThrow());
			assertEquals(8, sequence.last().orElseThrow());
			
		}
		
		
	}
	
	@Test
	public void emptyEditableSequenceEditionThrowsIndexOutOfBoundsException() {
		var all = List.<EditableSequence<Integer>>of(
			Array.empty(),
			Array.newArray(Integer.class, 0),
			Array.of(new Integer[0]),
			Sequence.builder().editable().empty()
		);
		
		for (var sequence : all) {
			assertTrue(sequence.count().isZero());
			assertThrows(IndexOutOfBoundsException.class, () -> sequence.setAt(0, 4));
		}
		
	}
	
	@Test
	public void contains() {
		var all = Array.<Assortment<Integer>>of(
			Array.of(1, 2, 3),
			Sequence.builder().editable().of(1, 2, 3),
			Sequence.builder().editable().of(0, 0, 1, 2, 3, 0, 0, 0).subSequence(2, 4),
			Sequence.builder().of(0, 0, 1, 2, 3, 0, 0, 0),
			DistinctAssortment.builder().of(1, 2, 3)
		);
		
		var candidates = Array.of(2, 3);
		for (var sequence : all) {
			assertTrue(sequence.contains(2), "Type " + sequence.getClass() + " does not contain 2. Elements are " + sequence);
			assertTrue(sequence.containsAll(candidates), "Type " + sequence.getClass() + " does not contain " + candidates + ". Elements are " + sequence);
			assertFalse(sequence.contains(90));
		}
		
		var repeating = Array.<Assortment<Integer>>of(
			Array.repeat(2, 3),
			Sequence.builder().withSize(3).repeat(2)
		);
		
		for (var sequence : repeating) {
			assertTrue(sequence.contains(2));
			assertFalse(sequence.contains(3));
			assertTrue(sequence.containsAll(Array.of(2, 2)));
			assertTrue(sequence.containsAll(Array.repeat(2, 2)));
			assertTrue(sequence.containsAll(Sequence.builder().withSize(3).repeat(2)));
			assertTrue(sequence.containsAll(Sequence.builder().of(2)));
			assertTrue(sequence.containsAll(DistinctAssortment.builder().of(2)));
			assertFalse(sequence.containsAll(Array.of(3, 4)));
			
		}
		
	}
	
	@Test
	public void sequencedDistinctAssortments() {
		
		var a = DistinctAssortment.builder().of("Zebra", "Apple", "Mango");
		
		var b = DistinctAssortment.builder().sequenced().of("Zebra", "Apple", "Mango");
		
		assertEquals(a, b);
		
		var s = Sequence.builder().of("Zebra", "Apple", "Mango");
		assertNotEquals(s, a.toSequence());
		assertEquals(s, b.toSequence());
		
		
	}
	
	@Test
	public void derivedSequenceIsConsistent() {
		var array = new String[]{"A", "B", "C"};
		
		var seq = new AbstractSequence<String>(){
			
			@Override
			protected int size() {
				return array.length;
			}
			
			@Override
			public Maybe<String> getAt(int index) {
				return Maybe.of(array[index]);
			}
		};
		
		var result = seq.toArray();
		
		assertEquals(3, result.length);
		assertEquals("A", result[0]);
		assertEquals("B", result[1]);
		assertEquals("C", result[2]);
	}
	
}

