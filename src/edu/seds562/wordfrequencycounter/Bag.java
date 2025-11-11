package edu.seds562.wordfrequencycounter;

import java.util.Arrays;

public class Bag<T> implements IBag<T> {
	private T[] bag;
	private int numberOfEntries;
	private boolean initialized = false;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;
	
	public Bag() {
		this(DEFAULT_CAPACITY);
	}
	
	public Bag(int capacity) {
		if (capacity <= MAX_CAPACITY) {
			@SuppressWarnings("unchecked")
			T[] tempBag = (T[]) new Object[capacity];
			bag = tempBag;
			numberOfEntries = 0;
			initialized = true;
		}
		else {
			throw new IllegalStateException(
					"Attempt to create a bag whose capacity exceeds allowed maximum."
			);
		}
	}
	
	private void checkInitialization() {
		if (!initialized) {
			throw new SecurityException("Bag is not initialized properly.");
		}
	}
	
	private void resize() {
		checkInitialization();
		if (bag.length == MAX_CAPACITY) return;
		int doubled = bag.length * 2;
		int newLength = (doubled > MAX_CAPACITY) ? MAX_CAPACITY : doubled;
		bag = Arrays.copyOf(bag, newLength);
	}

	@Override
	public boolean add(T newEntry) {
		checkInitialization();
		boolean result = true;
		if (isFull()) {
			resize();
		}
		
		if (isFull()) {
			result = false;
		}
		
		else {
			bag[numberOfEntries] = newEntry;
			numberOfEntries++;
		}
		return result;
	}

	@Override
	public boolean isEmpty() {
		checkInitialization();
		return numberOfEntries == 0;
	}

	@Override
	public boolean isFull() {
		checkInitialization();
		return numberOfEntries >= bag.length;
	}
	
	private int getIndexOf(T anEntry) {
		int where = -1;
		boolean found = false;
		int index = 0;
		while (!found && (index < numberOfEntries)) {
			if (anEntry.equals(bag[index])) {
				found = true;
				where = index;
			}
			index++;
		}
		return where;
	}

	@Override
	public T removeByIndex(int index) {
		checkInitialization();
		if (index < 0 || index >= numberOfEntries) return null;
		T removed = bag[index];
		bag[index] = bag[numberOfEntries - 1];
		numberOfEntries--;
		return removed;
	}

	@Override
	public boolean remove(T anEntry) {
		int index = getIndexOf(anEntry);
		if (index >= 0) {
			removeByIndex(index);
			return true;
		}
		return false;
	}

	@Override
	public T remove() {
		checkInitialization();
		if (isEmpty()) return null;
		T removed = bag[numberOfEntries - 1];
		bag[numberOfEntries - 1] = null;
		numberOfEntries--;
		return removed;
	}

	@Override
	public int getFrequencyOf(T anEntry) {
		checkInitialization();
		int frequency = 0;
		for (int index = 0; index < numberOfEntries; index++) {
			if (anEntry.equals(bag[index])) {
				frequency++;
			}
		}
		return frequency;
	}

	@Override
	public boolean contains(T anEntry) {
		checkInitialization();
		boolean found = false;
		int index = 0;
		
		while (!found && (index < numberOfEntries)) {
			if (anEntry.equals(bag[index])) {
				found = true;
			}
			index++;
		}
		return found;
	}

	@Override
	public void clear() {
		while (!isEmpty()) {
			remove();
		}
	}

	@Override
	public void displayItems() {
		checkInitialization();
		for (int index = 0; index < numberOfEntries; index++) {
			System.out.print(bag[index] + " ");
		}
		System.out.println();
	}

	@Override
	public int getCurrentSize() {
		return numberOfEntries;
	}

	@Override
	public T[] toArray() {
		checkInitialization();
		return Arrays.copyOf(bag, numberOfEntries);
	}

}
