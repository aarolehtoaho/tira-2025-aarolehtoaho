package oy.interact.tira.factories;

import oy.interact.tira.student.BinarySearchTree;
import oy.interact.tira.util.Tree;
import oy.interact.tira.student.Person;

public final class BSTFactory {

	private BSTFactory() {
		// empty
	}

	public static Tree<String, Integer> createStringIntegerBST() {
		return new BinarySearchTree<>();
	}

	public static Tree<String, Person> createStringPersonBST() {
		return new BinarySearchTree<>();
	}
}
