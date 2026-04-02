package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class VarDeclaration extends Instruction {
    private String type;
    private String id;
    private Object value;

    public VarDeclaration(String type, String id) {
        this.type = type;
        this.id = id;
        this.value = null;
    }

    public VarDeclaration(String type, String id, Object value) {
        this.type = type;
        this.id = id;
        this.value = value;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }

    @Override
    public <R> R accept(ArrayOperationsEvaluationVisitor<R> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        if (value == null) {
            return type + " " + id + " = null";
        }
        return type + " " + id + " = " + value;
    }
}