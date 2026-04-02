package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Sort extends SimpleOp {

    public Sort() {
        super("array");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "sort " + getData().toString();
    }
}