package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToDoubleOp extends ArrayOperationsBaseVisitor<DoubleOp> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToDoubleOp(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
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
    public DoubleOp visitUnion(ArrayOperationsParser.UnionContext ctx) {
        Union op = new Union();
        op.setLeftData(resolveVector(ctx.vector(0)));  // 1er vect
        op.setRightData(resolveVector(ctx.vector(1))); // 2e vect
        return op;
    }

    @Override
    public DoubleOp visitIntersection(ArrayOperationsParser.IntersectionContext ctx) {
        Intersection op = new Intersection();
        op.setLeftData(resolveVector(ctx.vector(0))); // 1er vect
        op.setRightData(resolveVector(ctx.vector(1))); // 2e vect
        return op;
    }

    @Override
    public DoubleOp visitDifference(ArrayOperationsParser.DifferenceContext ctx) {
        Difference op = new Difference();
        op.setLeftData(resolveVector(ctx.vector(0)));// 1er vect
        op.setRightData(resolveVector(ctx.vector(1))); // 2e vect
        return op;
    }
}