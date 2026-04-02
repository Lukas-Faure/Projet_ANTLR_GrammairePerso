package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class IsEmpty extends SimpleOp {

    public IsEmpty() {
        super("boolean");
    }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        if (getDataId() != null) {
            return "isempty " + getDataId(); // Cas ou c'est une variable
        }
        return "isempty " + getData().toString(); // Cas ou c'est un tableau
    }
}