package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.Instruction;
import model.ReadAnonArray;
import model.ReadAnonInt;

import java.util.HashMap;
import java.util.List;

public class AntlrToAnonInput extends ArrayOperationsBaseVisitor<Instruction> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToAnonInput(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public Instruction visitReadAnonArrayOp(ArrayOperationsParser.ReadAnonArrayOpContext ctx) {
        ReadAnonArray op = new ReadAnonArray();

        if (ctx.scalar().INT() != null) {
            op.setLength(Integer.parseInt(ctx.scalar().INT().getText()));
        } else {
            op.setLengthId(ctx.scalar().ID().getText());
        }

        return op;
    }

    @Override
    public Instruction visitReadAnonIntOp(ArrayOperationsParser.ReadAnonIntOpContext ctx) {
        return new ReadAnonInt();
    }
}