package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Mean extends SimpleOp {

    public Mean() {
        super("real");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "mean " + getData().toString();
    }
}