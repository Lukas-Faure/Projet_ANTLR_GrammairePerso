package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.IfStatement;
import model.Instruction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToIfStatement extends ArrayOperationsBaseVisitor<IfStatement> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;
    private AntlrToInstruction instructionVisitor;

    public AntlrToIfStatement(List<String> semanticErrors, HashMap<String, Variable> symbolTable, AntlrToInstruction instructionVisitor) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
        this.instructionVisitor = instructionVisitor;
    }

    @Override
    public IfStatement visitIfStatement(ArrayOperationsParser.IfStatementContext ctx) {
        IfStatement ifStmt = new IfStatement();
        int line = ctx.IF().getSymbol().getLine();
        int col = ctx.IF().getSymbol().getCharPositionInLine() + 1;

        // Gérer la condition
        if (ctx.condition().ID() != null) {
            String id = ctx.condition().ID().getText();
            if (!symbolTable.containsKey(id)) {
                semanticErrors.add("Error: condition variable '" + id + "' not declared (" + line + ", " + col + ")");
            } else if (!"boolean".equals(symbolTable.get(id).getType())) {
                semanticErrors.add("Error: condition variable '" + id + "' is not a boolean (" + line + ", " + col + ")");
            }
            ifStmt.setCondition(id);
        } else if (ctx.condition().simpleop() != null) {
            AntlrToSimpleOp simpleOpVisitor = new AntlrToSimpleOp(semanticErrors, symbolTable);
            Instruction op = simpleOpVisitor.visit(ctx.condition().simpleop());
            ifStmt.setCondition(op);
        }

        // Gérer l'execution apres if
        List<Instruction> thenInstructions = new ArrayList<>();
        ArrayOperationsParser.BlockContext thenCtx = ctx.block(0);
        for (ArrayOperationsParser.InstructionContext instrCtx : thenCtx.instruction()) {
            Instruction instr = instructionVisitor.visit(instrCtx);
            if (instr != null) {
                thenInstructions.add(instr);
            }
        }
        ifStmt.setThenBlock(thenInstructions);

        // Bloc else
        if (ctx.ELSE() != null && ctx.block().size() > 1) {
            List<Instruction> elseInstructions = new ArrayList<>();
            ArrayOperationsParser.BlockContext elseCtx = ctx.block(1);
            for (ArrayOperationsParser.InstructionContext instrCtx : elseCtx.instruction()) {
                Instruction instr = instructionVisitor.visit(instrCtx);
                if (instr != null) {
                    elseInstructions.add(instr);
                }
            }
            ifStmt.setElseBlock(elseInstructions);
        }

        return ifStmt;
    }
}