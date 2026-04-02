package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.MapOp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToMapOp extends ArrayOperationsBaseVisitor<MapOp> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToMapOp(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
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

    private ArrayList<Integer> resolveVector(ArrayOperationsParser.VectorContext ctx) {
        if (ctx.array() != null) {
            return new AntlrToArray().visit(ctx.array());
        } else {
            String id = ctx.ID().getText();
            int line = ctx.ID().getSymbol().getLine();
            int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

            if (!symbolTable.containsKey(id)) {
                semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
                return new ArrayList<>();
            }
            Variable var = symbolTable.get(id);
            if (!"array".equals(var.getType())) {
                semanticErrors.add("Error: variable '" + id + "' is not of type array (" + line + ", " + col + ")");
                return new ArrayList<>();
            }
            if (var.getValue() == null) {
                semanticErrors.add("Error: array variable '" + id + "' is not initialized (" + line + ", " + col + ")");
                return new ArrayList<>();
            }
            return (ArrayList<Integer>) var.getValue();
        }
    }

    @Override
    public MapOp visitMapOperation(ArrayOperationsParser.MapOperationContext ctx) {
        MapOp op = new MapOp();
        op.setOperator(ctx.operation().getText());
        op.setScalarData(resolveScalar(ctx.scalar()));
        op.setArrayData(resolveVector(ctx.vector()));
        return op;
    }
}