package model;

import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;
import java.util.ArrayList;
import java.util.List;

public class IfStatement extends Instruction {
    private Object condition; // String ou Instruction
    private List<Instruction> thenBlock;
    private List<Instruction> elseBlock;

    public IfStatement() {
        this.thenBlock = new ArrayList<>();
        this.elseBlock = new ArrayList<>();
    }

    public void setCondition(Object condition) { this.condition = condition; }
    public Object getCondition() { return condition; }

    public void setThenBlock(List<Instruction> thenBlock) { this.thenBlock = thenBlock; }
    public List<Instruction> getThenBlock() { return thenBlock; }

    public void setElseBlock(List<Instruction> elseBlock) { this.elseBlock = elseBlock; }
    public List<Instruction> getElseBlock() { return elseBlock; }

    @Override
    public <T> T accept(ArrayOperationsEvaluationVisitor<T> visitor) {
        return visitor.visit(this);
    }
}