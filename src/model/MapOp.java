package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;
import java.util.ArrayList;

public class MapOp extends Instruction {
    private String operator; // L'op à faire (add, sub, mul, div)
    private int scalarData;
    private ArrayList<Integer> arrayData;

    public MapOp() {
        this.arrayData = new ArrayList<>();
    }

    public void setOperator(String operator) { this.operator = operator; }
    public String getOperator() { return operator; }

    public void setScalarData(int scalar) { this.scalarData = scalar; }
    public int getScalarData() { return scalarData; }

    public void setArrayData(ArrayList<Integer> data) { this.arrayData = data; }
    public ArrayList<Integer> getArrayData() { return arrayData; }

    public String getResultType() { return "array"; }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "map " + operator + " " + scalarData + " " + arrayData.toString();
    }
}