package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public class ReadAnonArray extends Instruction {
    private Integer length;
    private String lengthId;

    public void setLength(Integer length) { this.length = length; }
    public Integer getLength() { return length; }

    public void setLengthId(String lengthId) { this.lengthId = lengthId; }
    public String getLengthId() { return lengthId; }

    public String getResultType() { return "array"; }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "readarray " + (lengthId != null ? lengthId : length);
    }
}