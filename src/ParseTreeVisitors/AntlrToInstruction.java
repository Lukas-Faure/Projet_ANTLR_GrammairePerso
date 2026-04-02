package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.Instruction;

import java.util.HashMap;
import java.util.List;

public class AntlrToInstruction extends ArrayOperationsBaseVisitor<Instruction> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToInstruction(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public Instruction visitSimpleopinstruction(ArrayOperationsParser.SimpleopinstructionContext ctx) {
        AntlrToSimpleOp visitor = new AntlrToSimpleOp(semanticErrors, symbolTable);
        return visitor.visit(ctx.simpleop());
    }

    @Override
    public Instruction visitVardeclinstruction(ArrayOperationsParser.VardeclinstructionContext ctx) {
        AntlrToVarDeclaration visitor = new AntlrToVarDeclaration(semanticErrors, symbolTable);
        return visitor.visit(ctx.vardecl());
    }

    @Override
    public Instruction visitAffectationinstruction(ArrayOperationsParser.AffectationinstructionContext ctx) {
        AntlrToAffectation visitor = new AntlrToAffectation(semanticErrors, symbolTable);
        return visitor.visit(ctx.affectation());
    }

    @Override
    public Instruction visitVaroutinstruction(ArrayOperationsParser.VaroutinstructionContext ctx) {
        AntlrToVarOut visitor = new AntlrToVarOut(semanticErrors, symbolTable);
        return visitor.visit(ctx.varout());
    }

    @Override
    public Instruction visitReadarrayinstruction(ArrayOperationsParser.ReadarrayinstructionContext ctx) {
        AntlrToReadArray visitor = new AntlrToReadArray(semanticErrors, symbolTable);
        return visitor.visit(ctx.readarray());
    }

    @Override
    public Instruction visitIfinstruction(ArrayOperationsParser.IfinstructionContext ctx) {
        AntlrToIfStatement visitor = new AntlrToIfStatement(semanticErrors, symbolTable, this);
        return visitor.visit(ctx.ifStatement());
    }
}