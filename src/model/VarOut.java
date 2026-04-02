package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class VarOut extends Instruction {
    private String id;

    public VarOut(String id) {
        this.id = id;
    }

    public String getId() { return id; }

    @Override
    public <R> R accept(ArrayOperationsEvaluationVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return id;
    }
}