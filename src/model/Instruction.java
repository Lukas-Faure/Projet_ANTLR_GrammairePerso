package model;
import EvaluationWithVisitor.ArrayOperationsEvaluationVisitor;

public abstract class Instruction {

    public Instruction() {
        super();
    }

    public abstract <R> R accept(ArrayOperationsEvaluationVisitor<R> visitor);

}