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
		this.pairArray = (Pair<K, V>[])new Pair[INITIAL_CAPACITY];
		this.size = 0;
	}

	@SuppressWarnings("unchecked")
	public HashTableDictionary(int capacity) {
		this.pairArray = (Pair<K, V>[])new Pair[capacity];
		this.size = 0;
	}
 
	@Override
	public V add(K key, V value) throws OutOfMemoryError, IllegalArgumentException {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Invalid arguments");
		}
		if (getFillFactor() >= FILL_FACTOR_LIMIT) {
			reallocate();
		}

		int keyHash = key.hashCode();
		int keyIndex = calculateIndex(keyHash, capacity());
		int index = probe(pairArray, keyIndex, key);
		if (index != keyIndex) {
			addCollided++;
		}

		V oldValue = null;
		if (pairArray[index] != null) {
			oldValue = pairArray[index].getValue();
			pairArray[index].setValue(value);
		} else {
			pairArray[index] = new Pair<>(key, value);
			size++;
		}

		return oldValue;
	}

	@Override
	public V get(K key) throws IllegalArgumentException {
		if (key == null) {
			throw new IllegalArgumentException("Key is null");
		}

		int keyHash = key.hashCode();
		int index = calculateIndex(keyHash, capacity());
		index = probe(pairArray, index, key);

		if (pairArray[index] == null) {
			return null;
		}
		return pairArray[index].getValue();
	}

	@Override
	public int size() {
		return this.size;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void clear() {
		this.pairArray = (Pair<K, V>[])new Pair[INITIAL_CAPACITY];
		this.size = 0;
		clearCounters();
	}

	@Override
	public Pair<K,V> [] toArray() throws OutOfMemoryError {
		@SuppressWarnings("unchecked")
		Pair<K, V>[] result = (Pair<K, V>[])new Pair[size];

		int resultArrayIndex = 0;
		int originalArrayIndex = 0;
		while (originalArrayIndex < capacity()) {
			if (pairArray[originalArrayIndex] == null) {
				originalArrayIndex++;
				continue;
			}
			result[resultArrayIndex++] = pairArray[originalArrayIndex++];
		}

		assert resultArrayIndex == size;
		return result;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public void compress() throws OutOfMemoryError {
		clearCounters();
		int newCapacity = (int)(size / (double)FILL_FACTOR_LIMIT);
		@SuppressWarnings("unchecked")
		Pair<K, V>[] newPairArray = (Pair<K, V>[])new Pair[newCapacity];

		for (int oldArrayIndex = 0; oldArrayIndex < capacity(); oldArrayIndex++) {
			if (pairArray[oldArrayIndex] == null) {
				continue;
			}
			K key = pairArray[oldArrayIndex].getKey();
			int newHash = key.hashCode();
			int newArrayIndex = calculateIndex(newHash, newCapacity);
			newArrayIndex = probe(newPairArray, newArrayIndex, key);

			newPairArray[newArrayIndex] = pairArray[oldArrayIndex];
		}

		this.pairArray = newPairArray;
	}

	@Override
	public int capacity() {
		return this.pairArray.length;
	}

	private double getFillFactor() {
		return size / (double)pairArray.length;
	}

	private void reallocate() throws OutOfMemoryError {
        if (capacity() > Integer.MAX_VALUE / 2) {
            throw new OutOfMemoryError("Hash table has max capacity");
        }
		clearCounters();

		int newCapacity = 2 * capacity();
		@SuppressWarnings("unchecked")
		Pair<K, V>[] newPairArray = (Pair<K, V>[])new Pair[newCapacity];

		for (int oldArrayIndex = 0; oldArrayIndex < capacity(); oldArrayIndex++) {
			if (pairArray[oldArrayIndex] == null) {
				continue;
			}
			K key = pairArray[oldArrayIndex].getKey();
			int newHash = key.hashCode();
			int newArrayIndex = calculateIndex(newHash, newCapacity);
			newArrayIndex = probe(newPairArray, newArrayIndex, key);

			newPairArray[newArrayIndex] = pairArray[oldArrayIndex];
		}

		this.pairArray = newPairArray;
	}

	private void clearCounters() {
		this.addCollided = 0;
		this.totalCollisionCount = 0;
		this.maxProbingSteps = 0;
	}

	private int calculateIndex(int hash, int arrayCapacity) {
		int positiveHash = hash & Integer.MAX_VALUE;
		int narrowedIndex = positiveHash % arrayCapacity;
		assert narrowedIndex >= 0 && narrowedIndex < arrayCapacity;
		return narrowedIndex;
	}

	private int probe(Pair<K, V>[] array, int index, K key) throws IllegalArgumentException {
		if (array == null || key == null) {
			throw new IllegalArgumentException("Invalid arguments");
		}
		if (index < 0 || index >= array.length) {
			throw new IllegalArgumentException("Index not narrowed properly to array size");
		}
		int probeCounter = 0;
		int probeIndex = index;
		while (true) {
			if (array[probeIndex] == null || array[probeIndex].getKey().equals(key)) {
				break;
			}
			if (array.length < 512) {
				probeIndex = (probeIndex + 1) % array.length;
			} else {
				int c1 = 1; // Test the values c1 and c2
				int c2 = 1;
				int preventIndexOverFlow = (index + c1 * probeCounter + c2 * probeCounter * probeCounter) & Integer.MAX_VALUE;
				probeIndex = preventIndexOverFlow % array.length;
				assert probeIndex >= 0;
			}
			probeCounter++;
		}

		totalCollisionCount += probeCounter;
		if (probeCounter > maxProbingSteps) {
			maxProbingSteps = probeCounter;
		}

		return probeIndex;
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
		// Make sure you calculate, collect and maintain these values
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
