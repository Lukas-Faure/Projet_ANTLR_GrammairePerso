package model;

import java.util.ArrayList;

public abstract class IntArrayOp extends Instruction {
    private int scalarData;
    private ArrayList<Integer> arrayData;
    private String resultType;

    public IntArrayOp() {
        this.resultType = "int";
        this.arrayData = new ArrayList<>();
    }

    public void setScalarData(int scalar) { this.scalarData = scalar; }
    public int getScalarData() { return scalarData; }

    public void setArrayData(ArrayList<Integer> data) { this.arrayData = data; }
    public ArrayList<Integer> getArrayData() { return arrayData; }

    public String getResultType() { return resultType; }
}