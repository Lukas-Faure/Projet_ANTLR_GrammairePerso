package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToSimpleOp extends ArrayOperationsBaseVisitor<SimpleOp> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToSimpleOp(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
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

            // On récupère le tableau complet
            ArrayList<Integer> fullArray = (ArrayList<Integer>) var.getValue();

            //Si la syntaxe est un ID '[' INT '..' INT ']'
            if (ctx.INT() != null && ctx.INT().size() == 2) {
                int start = Integer.parseInt(ctx.INT(0).getText());
                int end = Integer.parseInt(ctx.INT(1).getText());

                if (start < 0 || end >= fullArray.size() || start > end) {
                    semanticErrors.add("Error: interval [" + start + ".." + end + "] is out of bounds for array '" + id + "' of size " + fullArray.size() + " (" + line + ", " + col + ")");
                    return new ArrayList<>();
                }

                // On extrait et on renvoie juste la sous-partie du tableau
                return new ArrayList<>(fullArray.subList(start, end + 1));
            }

            // Si ce n'est pas un intervalle, on renvoie le tableau complet
            return fullArray;
        }
    }

    @Override
    public SimpleOp visitSum(ArrayOperationsParser.SumContext ctx) {
        Sum op = new Sum();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitMin(ArrayOperationsParser.MinContext ctx) {
        Min op = new Min();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitMax(ArrayOperationsParser.MaxContext ctx) {
        Max op = new Max();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitProd(ArrayOperationsParser.ProdContext ctx) {
        Prod op = new Prod();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitSort(ArrayOperationsParser.SortContext ctx) {
        Sort op = new Sort();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitSecondmin(ArrayOperationsParser.SecondminContext ctx) {
        SecondMin op = new SecondMin();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitSecondmax(ArrayOperationsParser.SecondmaxContext ctx) {
        SecondMax op = new SecondMax();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitMedian(ArrayOperationsParser.MedianContext ctx) {
        Median op = new Median();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitMean(ArrayOperationsParser.MeanContext ctx) {
        Mean op = new Mean();
        op.setData(resolveVector(ctx.vector()));
        return op;
    }

    @Override
    public SimpleOp visitIsempty(ArrayOperationsParser.IsemptyContext ctx) {
        IsEmpty op = new IsEmpty();

        if (ctx.vector().array() != null) {
            // C'est un tableau
            op.setData(new AntlrToArray().visit(ctx.vector().array()));
        } else {
            // C'est une variable
            String id = ctx.vector().ID().getText();
            int line = ctx.vector().ID().getSymbol().getLine();
            int col = ctx.vector().ID().getSymbol().getCharPositionInLine() + 1;

            if (!symbolTable.containsKey(id)) {
                semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            } else if (!"array".equals(symbolTable.get(id).getType())) {
                semanticErrors.add("Error: variable '" + id + "' is not of type array (" + line + ", " + col + ")");
            }
            op.setDataId(id);
        }
        return op;
    }
}