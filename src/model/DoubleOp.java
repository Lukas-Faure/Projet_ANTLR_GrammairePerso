package model;

import java.util.ArrayList;

public abstract class DoubleOp extends Instruction {
    private ArrayList<Integer> leftData;
    private ArrayList<Integer> rightData;
    private String resultType;

    public DoubleOp() {
        this.resultType = "array";
        this.leftData = new ArrayList<>();
        this.rightData = new ArrayList<>();
    }

    public void setLeftData(ArrayList<Integer> data) { this.leftData = data; }
    public ArrayList<Integer> getLeftData() { return leftData; }

    public void setRightData(ArrayList<Integer> data) { this.rightData = data; }
    public ArrayList<Integer> getRightData() { return rightData; }

    public String getResultType() { return resultType; }
}