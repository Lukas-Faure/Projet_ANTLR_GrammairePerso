package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.Instruction;
import model.Program;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToProgram extends ArrayOperationsBaseVisitor<Program> {

    public List<String> semanticErrors;
    public HashMap<String, Variable> symbolTable;

    public AntlrToProgram() {
        this.semanticErrors = new ArrayList<>();
        this.symbolTable = new HashMap<>();
    }

    @Override
    public Program visitProgram(ArrayOperationsParser.ProgramContext ctx) {
        Program prog = new Program();

        AntlrToInstruction instrVisitor = new AntlrToInstruction(semanticErrors, symbolTable);

        for (int i = 0; i < ctx.getChildCount() - 1; i++) {
            Instruction instr = instrVisitor.visit(ctx.getChild(i));
            if (instr != null) {
                prog.instructions.add(instr);
            }
        }
        return prog;
    }
}