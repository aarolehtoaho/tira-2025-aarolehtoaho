package oy.tol.tira.task_01;

class ArrayReversals {

	/**
	 * Returns a new array where the elements from input array are in reversed order.
	 * 
	 * When executed, the elements in the returned array are the same, but
	 * in reverse order. Original array is not modified.
	 * 
	 * The array parameter:
	 * - must not be null
	 * - must have at least two elements
	 * - the elements in the array must be non-null.
	 * 
	 * @param input Array to reverse.
	 * @throws IllegalArgumentException If the array is not according to the specs.
	 * @return Returns a new array where the elements of the input array are in reversed order.
	 */	
	static Integer [] reversed(Integer [] input) {
		preCondition(input);

		Integer [] output = new Integer[input.length];
		int index = 0;
		int addIndex = input.length - 1;
		for (/*empty*/; index < input.length; index++) {
			assert(index + addIndex == input.length - 1);
			output[addIndex] = input[index];
			assert(input[index].equals(output[addIndex]));
			addIndex--;
		}
		assert(index == input.length) : index;

		postCondition(input, output);

		return output;
	}

	static Integer [] copyOf(Integer [] array) {
		Integer [] newArray = new Integer[array.length];
		int addIndex = 0;
		for (Integer value : array) {
			newArray[addIndex++] = value;
		}
		return newArray;
	}

	private static void preCondition(Integer [] array) {
		if (array == null) {
			throw new IllegalArgumentException("Input array must not be null");
		}
		if (array.length < 2) {
			throw new IllegalArgumentException("Input array must have at least two elements");
		}
		for (Integer value: array) {
			if (value == null) {
				throw new IllegalArgumentException("Array to reverse must not contain nulls");
			}
		}
	}

	private static void postCondition(final Integer [] input, final Integer [] output) {
		assert(input.length == output.length);
		for (int i = 0; i < input.length; i++) {
			assert(input[i].equals(output[output.length - 1 - i]));
			/*
			3: Testing array with even (6) number of elements reversed()
			Original:
			[1, 2, 3, 4, 5, 6]
			Exception in thread "main" java.lang.AssertionError
        	at oy.tol.tira.task_01.ArrayReversals.postCondition(ArrayReversals.java:61)
			*/
		}
	}
}
