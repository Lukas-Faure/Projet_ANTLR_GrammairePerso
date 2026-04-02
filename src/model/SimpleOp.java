package model;

import java.util.ArrayList;

public abstract class SimpleOp extends Instruction {
    private ArrayList<Integer> data;
    private String dataId;
    private final String resultType;

    public SimpleOp(String resultType) {
        this.resultType = resultType;
        this.data = new ArrayList<>();
    }

    public void setData(ArrayList<Integer> data) {
        this.data = data;
    }

    public ArrayList<Integer> getData() {
        return data;
    }

    public String getResultType() {
        return resultType;
    }

    public void setDataId(String dataId) { this.dataId = dataId; }
    public String getDataId() { return dataId; }
}