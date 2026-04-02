package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Median extends SimpleOp {
    public Median() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "median " + getData().toString();
    }
}