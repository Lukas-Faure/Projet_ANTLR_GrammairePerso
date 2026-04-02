package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class Affectation extends Instruction {
    private String id;
    private Object value;

    public Affectation(String id, Object value) {
        this.id = id;
        this.value = value;
    }

    public String getId() { return id; }
    public Object getValue() { return value; }

    @Override
    public <R> R accept(ArrayOperationsEvaluationVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return id + " = " + value;
    }
}