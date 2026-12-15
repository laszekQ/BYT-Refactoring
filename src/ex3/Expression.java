package ex3;

/*
Here, op was passed as a single character, which made us use a switch-case structure in evaluate(),
which is a seriously unoptimal approach, because of the hardcoded characters/strings we'll have to use, the
evaluate() method growing over time if we add any new operations, and even adding new operations is a problem, because
if we'd want to add something like square root, or any trigonometrical function, we'd want to use its proper name:
sqrt, sin, cos, etc. but using a char isn't suitable for it.
Here we apply the technique: Replace Conditional with Polymorphism. replace the char with a new enum Operation, where
each enum type will implement an apply() method where the logic will be performed. this way, we can replace the whole
switch-case structure with 1 line.
one could argue that this will break potential expression parsing when passing them as a string, but in this case
we can use a map to map strings to enums.

The rewrite required to adjust the test calls.
*/

public class Expression {

	private Operation op;

	private Expression left;

	private Expression right;

	private int constant;

	public Expression(int constant) {
		this.op = null;
		this.constant = constant;
	}

	public Expression(Operation op, Expression left, Expression right) {
		this.op = op;
		this.left = left;
		this.right = right;
	}

	public int evaluate() {
		return op == null ? constant : op.apply(left, right);
	}
}
