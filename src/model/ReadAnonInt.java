package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class ReadAnonInt extends Instruction {

    public String getResultType() { return "int"; }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "readint";
    }
}