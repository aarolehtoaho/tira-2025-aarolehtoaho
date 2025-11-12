package oy.interact.tira.factories;

import oy.interact.tira.student.HashTableDictionary;
import oy.interact.tira.util.Dictionary;

public final class HashTableFactory {
	private HashTableFactory() {
		// empty
	}

	public static <K, V> Dictionary<K,V> createHashTable() {
		return new HashTableDictionary<>();
	}

	public static <K, V> Dictionary<K, V> createHashTableWithCapacity(int capacity) {
		return new HashTableDictionary<>(capacity);
	}

}
