package utils;

import model.*;

public class PrintTheModel {

    public static void printProg(Program program) {
        System.out.println("[");
        for (Instruction instr : program.instructions) {
            printInstruction(instr, 4);
        }
        System.out.println("]");
    }

    public static void printInstruction(Instruction instruction, int indent) {
        if (instruction instanceof Sum) {
            Sum sum = (Sum) instruction;
            printIndent(indent);
            System.out.println("classe Sum : (data = " + sum.getData() + ")");

        } else if (instruction instanceof Prod) {
            Prod prod = (Prod) instruction;
            printIndent(indent);
            System.out.println("classe Prod : (data = " + prod.getData() + ")");

        } else if (instruction instanceof Min) {
            Min min = (Min) instruction;
            printIndent(indent);
            System.out.println("classe Min : (data = " + min.getData() + ")");

        } else if (instruction instanceof Max) {
            Max max = (Max) instruction;
            printIndent(indent);
            System.out.println("classe Max : (data = " + max.getData() + ")");

        } else if (instruction instanceof Sort) {
            Sort sort = (Sort) instruction;
            printIndent(indent);
            System.out.println("classe Sort : (data = " + sort.getData() + ")");

        }
        else {
            printIndent(indent);
            System.out.println("classe Inconnue : " + instruction.toString());
        }
    }

    private static void printIndent(int indent) {
        for (int i = 0; i < indent; i++) {
            System.out.print(' ');
        }
    }
}