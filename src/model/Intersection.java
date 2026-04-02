package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Intersection extends DoubleOp {
    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }
    @Override
    public String toString() {
        return "intersection " + getLeftData() + " " + getRightData();
    }
}