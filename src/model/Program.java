package model;

import java.util.ArrayList;

public class Program {
    public ArrayList<Instruction> instructions;

    public Program() {
        this.instructions = new ArrayList<>();
    }

    public void addInstruction(Instruction instruction) {
        this.instructions.add(instruction);
    }


}