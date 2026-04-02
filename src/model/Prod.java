package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Prod extends SimpleOp {

    public Prod() {
        super("int");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "prod " + getData().toString();
    }
}