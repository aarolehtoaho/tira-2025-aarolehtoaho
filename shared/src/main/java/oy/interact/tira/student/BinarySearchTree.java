package oy.interact.tira.student;

import oy.interact.tira.util.Pair;

import oy.interact.tira.util.Tree;

public class BinarySearchTree<K extends Comparable<K>, V> implements Tree<K, V> {

	private Node<K, V> root;

	int size;
	int maxDepth;

	public BinarySearchTree() {
		size = 0;
		maxDepth = 0;
	}

	@Override
	public V add(K key, V value) throws OutOfMemoryError, IllegalArgumentException {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Key and value must not be null");
		}
		if (root == null) {
			root = new Node<>(key, value);
			size++;
			maxDepth = 1;
			return null;
		}

		Node<K, V> currentNode = root;
		int currentDepth = 0;

		while (true) {
			if (currentNode.key.compareTo(key) == 0) {
				V oldValue = currentNode.value;
				currentNode.value = value;
				return oldValue;
			}
			currentDepth++;
			if (currentNode.key.compareTo(key) > 0) {
				if (currentNode.leftChild != null) {
					currentNode = currentNode.leftChild;
					continue;
				}
				currentNode.leftChild = new Node<>(key, value);
				size++;
				if (currentDepth > maxDepth) {
					maxDepth++;
				}
				return null;
			}
			if (currentNode.key.compareTo(key) < 0) {
				if (currentNode.rightChild != null) {
					currentNode = currentNode.rightChild;
					continue;
				}
				currentNode.rightChild = new Node<>(key, value);
				size++;
				if (currentDepth > maxDepth) {
					maxDepth++;
				}
				return null;
			}
		}
	}

	@Override
	public V get(K key) throws IllegalArgumentException {
		if (key == null) {
			throw new IllegalArgumentException("Key is null");
		}

		Node<K, V> currentNode = root;

		while (currentNode != null) {
			if (currentNode.key.compareTo(key) == 0) {
				return currentNode.value;
			}
			currentNode = currentNode.key.compareTo(key) > 0 ? currentNode.leftChild 
															 : currentNode.rightChild;
		}
		return null;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public void clear() {
		root = null;
		size = 0;
		maxDepth = 0;
	}

	@Override
	public boolean isEmpty() {
		return root == null;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Pair<K, V>[] toArray() throws OutOfMemoryError {
		Pair<K, V>[] array = new Pair[size];
		int[] addIndex = {0};

		bstInOrder(root, array, addIndex);

		assert addIndex[0] == size;
		return array;
	}

	private void bstInOrder(Node<K, V> node, Pair<K, V>[] array, int[] addIndex) {
		if (node != null) {
			bstInOrder(node.leftChild, array, addIndex);
			array[addIndex[0]++] = new Pair<>(node.key, node.value);
			bstInOrder(node.rightChild, array, addIndex);
		}
	}

	@Override
	public BSTStats getStats() {
		BSTStats stats = new BSTStats();

		stats.minDepth = getMinDepth(root, 0);
		stats.maxDepth = this.maxDepth;
		stats.size = size();

		return stats;
	}

	private int getMinDepth(Node<K, V> node, int depth) {
		if (node.leftChild == null || node.rightChild == null) {
			return depth;
		}
		int leftDepth = getMinDepth(node.leftChild, depth + 1);
		int rightDepth = getMinDepth(node.rightChild, depth + 1);
		return leftDepth < rightDepth ? leftDepth : rightDepth;
	}

	public class BSTStats implements Tree.Stats {
		public int minDepth = Integer.MAX_VALUE;
		public int maxDepth = 0;
		public int size = 0;

		@Override
		public String getStats() {
			return String.format
			(
				"Tree size: %,d%nMin Depth: %d%nMax Depth: %d%n",
				this.size,
				this.minDepth,
				this.maxDepth
			);
		}
	}

	private class Node<Key extends Comparable<K>, Value>  {
		Key key;
		Value value;
		Node<Key, Value> leftChild = null;
		Node<Key, Value> rightChild = null;

		public Node(Key key, Value value) {
			this.key = key;
			this.value = value;
		}
	}
}
