package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Min extends SimpleOp {

    public Min() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "min " + getData().toString();
    }
}