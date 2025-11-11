package oy.interact.tira.student;

import oy.interact.tira.util.Pair;
import oy.interact.tira.util.Dictionary;

public class HashTableDictionary<K, V> implements Dictionary<K,V> {

	private static final double FILL_FACTOR_LIMIT = 0.6;
	private static final int INITIAL_CAPACITY = 16;
	private Pair<K, V>[] pairArray;
	private int size;

	// STUDENT TODO: remember to clear the counters below in
	// - clear()
	// - just before reallocation happens
	// - maintain the values when adding to the hash table!
	// - the values are used in getStats and printed out by some tests!

	/** How many times adding collided in the _first_ index that was tried? */
	private int addCollided = 0;
	/** How many times collisions happended _including_ when probing? */
	private int totalCollisionCount = 0;
	/** What was the max number of probing steps add had to go through before free slot was found? */
	private int maxProbingSteps = 0;

	@SuppressWarnings("unchecked")
	public HashTableDictionary() {
		this.pairArray = (Pair<K, V>[])new Object[INITIAL_CAPACITY];
		this.size = 0;
	}

	@SuppressWarnings("unchecked")
	public HashTableDictionary(int capacity) {
		this.pairArray = (Pair<K, V>[])new Object[capacity];
		this.size = 0;
	}
 
	@Override
	public V add(K key, V value) throws OutOfMemoryError, IllegalArgumentException {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Invalid arguments");
		}
		if (getFillFactor() >= FILL_FACTOR_LIMIT) {
			clearCounters();
			reallocate();
		}

		int keyHash = key.hashCode();
		int index = calculateIndex(keyHash);
		assert index > 0 || index < capacity();
		index = probe(index, key);

		V oldValue = null;
		if (pairArray[index] != null) {
			oldValue = pairArray[index].getValue();
			pairArray[index].setValue(value);
		} else {
			pairArray[index] = new Pair<>(key, value);
		}

		return oldValue;
	}

	@Override
	public V get(K key) throws IllegalArgumentException {
		// STUDENT TODO: implement getting from a hashtable correctly (O(1))
		return null;
	}

	@Override
	public int size() {
		return this.size;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void clear() {
		this.pairArray = (Pair<K, V>[])new Object[INITIAL_CAPACITY];
		this.size = 0;
		clearCounters();
	}

	@Override
	@SuppressWarnings("unchecked")
	public Pair<K,V> [] toArray() throws OutOfMemoryError {
		// STUDENT TODO: implement this correctly (O(n))
		return null;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public void compress() throws OutOfMemoryError {
		// STUDENT TODO: implement this correctly (O(n))
	}

	@Override
	public int capacity() {
		return this.pairArray.length;
	}

	private double getFillFactor() {
		return size / (double)pairArray.length;
	}

	private void reallocate() throws OutOfMemoryError {
		// O(n)
	}

	private void clearCounters() {
		this.addCollided = 0;
		this.totalCollisionCount = 0;
		this.maxProbingSteps = 0;
	}

	private int calculateIndex(int hash) {
		// TODO
		return -1;
	}

	private int probe(int index, K key) {
		// TODO: update counters here !!
		while (pairArray[index] != null || !pairArray[index].getKey().equals(key)) {
			index++;
			if (index == capacity() - 1) {
				index = 0;
			}
		}
		return index;
	}

	// STUDENT: No need to touch this
	public class HashTableStats implements Dictionary.Stats {
		public int arrayLength = 0;
		public double fillFactor = 0; // in percents
		public int addCollisions = 0;
		public int totalCollisions = 0;
		public int maxProbingSteps = 0;
		public int size = 0;

		@Override
		public String getStats() {
			return String.format
			(
				"Array length: %d%nElements: %,d%nFill factor: %.2f%nAdd collisions: %d%nTotal collisions: %d%nMax Probing Steps: %d%n",
				this.arrayLength,
				this.size,
				this.fillFactor,
				this.addCollisions,
				this.totalCollisions,
				this.maxProbingSteps
			);
		}
	}

	@Override
	public Stats getStats() {
		HashTableStats stats = new HashTableStats();
		// STUDENT TODO: make sure you calculate, collect and maintain these values
		// in your implementation correctly! Set the values of the 
		// stats from the hashtable member variables and the stats values you maintain:
		stats.arrayLength = capacity();
		stats.size = size;
		stats.fillFactor = getFillFactor();
		stats.addCollisions = addCollided;
		stats.totalCollisions = totalCollisionCount;
		stats.maxProbingSteps = maxProbingSteps;
		return stats;
	}
	
}
