package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.ReadArray;

import java.util.HashMap;
import java.util.List;

public class AntlrToReadArray extends ArrayOperationsBaseVisitor<ReadArray> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToReadArray(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    private int resolveScalar(ArrayOperationsParser.ScalarContext ctx) {
        if (ctx.INT() != null) {
            return Integer.parseInt(ctx.INT().getText());
        } else {
            String id = ctx.ID().getText();
            int line = ctx.ID().getSymbol().getLine();
            int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

            if (!symbolTable.containsKey(id)) {
                semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
                return 0;
            }
            Variable var = symbolTable.get(id);
            if (!"int".equals(var.getType())) {
                semanticErrors.add("Error: variable '" + id + "' is not of type int (" + line + ", " + col + ")");
                return 0;
            }
            if (var.getValue() == null) {
                semanticErrors.add("Error: int variable '" + id + "' is not initialized (" + line + ", " + col + ")");
                return 0;
            }
            return (int) var.getValue();
        }
    }

    @Override
    public ReadArray visitReadarray(ArrayOperationsParser.ReadarrayContext ctx) {
        ReadArray op = new ReadArray();
        op.setLength(resolveScalar(ctx.scalar()));

        String targetId = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(targetId)) {
            semanticErrors.add("Error: variable '" + targetId + "' not declared (" + line + ", " + col + ")");
        } else if (!"array".equals(symbolTable.get(targetId).getType())) {
            semanticErrors.add("Error: variable '" + targetId + "' is not of type array (" + line + ", " + col + ")");
        }

        op.setTargetId(targetId);
        return op;
    }
}