package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class NbValSup extends IntArrayOp {
    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "nbvalsup " + getScalarData() + " " + getArrayData();
    }
}