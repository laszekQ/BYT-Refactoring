package ex1;

public class Matcher {
	public Matcher() {
	}

	/*
	1. length check takes is a single operation which can let us return before performing the clipping, saving time
	in cases when the length differs, so i moved it to be the first operation
	2. both for-loops iterate over the same elements of the actual array, and the business logic allows us to
	combine them into one, clipping the elements before comparison, instead of traversing the array 2 times
	*/
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		// Check for length differences
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < actual.length; i++) {
			// Clip "too-large" values
			if (actual[i] > clipLimit)
				actual[i] = clipLimit;

			// Check each entry
			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		}

		return true;
	}
}