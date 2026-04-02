package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class SecondMax extends SimpleOp {
    public SecondMax() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "secondmax " + getData().toString();
    }
}