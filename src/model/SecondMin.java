package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class SecondMin extends SimpleOp {
    public SecondMin() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "secondmin " + getData().toString();
    }
}