package ex1;

public class Matcher {
	public Matcher() {
	}

	/*
	1. length check takes is a single operation which can let us return before performing the clipping, saving time
	in cases when the length differs, so i moved it to be the first operation
	2. both for-loops iterate over the same elements of the actual array, and the business logic allows us to
	combine them into one, clipping the elements before comparison, instead of traversing the array 2 times
	3. moving the check for values and clipping to separate methods for reusability (Extract Method)
	*/
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		// Check for length differences
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < actual.length; i++)
			// Check each entry
			if (!approximately(expected[i], clip(actual[i], clipLimit), delta))
				return false;

		return true;
	}

	private int clip(int x, int limit)
	{
		return Math.min(x, limit);
	}

	private boolean approximately(int x, int y, int delta)
	{
		return Math.abs(x - y) <= delta;
	}
}