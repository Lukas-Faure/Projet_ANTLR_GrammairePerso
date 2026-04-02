package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Sum extends SimpleOp {

    public Sum() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "sum " + getData().toString();
    }
}