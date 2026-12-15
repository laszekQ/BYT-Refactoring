package ex3;

public enum Operation {
    ADD { public int apply(Expression x, Expression y) {return x.evaluate() + y.evaluate();}},
    SUBTRACT { public int apply(Expression x, Expression y) {return x.evaluate() - y.evaluate();}},
    MULTIPLY { public int apply(Expression x, Expression y) {return x.evaluate() * y.evaluate();}},
    DIVIDE { public int apply(Expression x, Expression y) {return x.evaluate() / y.evaluate();}};

    abstract int apply(Expression x, Expression y);
}
