package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Max extends SimpleOp {

    public Max() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "max " + getData().toString();
    }
}