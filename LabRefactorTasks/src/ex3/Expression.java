package ex3;

public class Expression {
    private final Operation operation;
    private final int constant;
    private final Expression left;
    private final Expression right;

    public Expression(int constant) {
        this.constant = constant;
        this.operation = null;
        this.left = null;
        this.right = null;
    }

    public Expression(char symbol, Expression left, Expression right) {
        this.constant = 0;
        this.operation = chooseOperation(symbol);
        this.left = left;
        this.right = right;
    }

    public int evaluate() {
        if (operation == null) {
            return constant;
        }
        return operation.apply(left.evaluate(), right.evaluate());
    }

    private Operation chooseOperation(char symbol) {
        switch (symbol) {
            case '+': return (a, b) -> a + b;
            case '-': return (a, b) -> a - b;
            case '*': return (a, b) -> a * b;
            case '/': return (a, b) -> a / b;
            default: return (a, b) -> { throw new IllegalStateException("Unknown operation: " + symbol); };
        }
    }

    private interface Operation {
        int apply(int a, int b);
    }
}
