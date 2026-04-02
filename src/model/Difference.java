package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Difference extends DoubleOp {
    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }
    @Override
    public String toString() {
        return "difference " + getLeftData() + " " + getRightData();
    }
}