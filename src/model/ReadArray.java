package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class ReadArray extends Instruction {
    private int length;
    private String targetId;

    public void setLength(int length) { this.length = length; }
    public int getLength() { return length; }

    public void setTargetId(String targetId) { this.targetId = targetId; }
    public String getTargetId() { return targetId; }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "readarray " + length + " " + targetId;
    }
}