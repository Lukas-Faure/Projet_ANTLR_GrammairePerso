package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.VarDeclaration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToVarDeclaration extends ArrayOperationsBaseVisitor<VarDeclaration> {

    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToVarDeclaration(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public VarDeclaration visitVarint(ArrayOperationsParser.VarintContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine();

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "int"));
        }
        return new VarDeclaration("int", id);
    }

    @Override
    public VarDeclaration visitInitvarint(ArrayOperationsParser.InitvarintContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine();
        int value = Integer.parseInt(ctx.INT().getText());

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "int", value));
        }
        return new VarDeclaration("int", id, value);
    }

    @Override
    public VarDeclaration visitVararray(ArrayOperationsParser.VararrayContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine();

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "array"));
        }
        return new VarDeclaration("array", id);
    }

    @Override
    public VarDeclaration visitInitvararray(ArrayOperationsParser.InitvararrayContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine();

        AntlrToArray arrayVisitor = new AntlrToArray();
        ArrayList<Integer> arrayValue = arrayVisitor.visit(ctx.array());

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "array", arrayValue));
        }
        return new VarDeclaration("array", id, arrayValue);
    }

    @Override
    public VarDeclaration visitVarreal(ArrayOperationsParser.VarrealContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "real"));
        }
        return new VarDeclaration("real", id);
    }

    @Override
    public VarDeclaration visitInitvarreal(ArrayOperationsParser.InitvarrealContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;
        float value = Float.parseFloat(ctx.FLOAT().getText());

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "real", value));
        }
        return new VarDeclaration("real", id, value);
    }

    @Override
    public VarDeclaration visitVarboolean(ArrayOperationsParser.VarbooleanContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "boolean"));
        }
        return new VarDeclaration("boolean", id);
    }

    @Override
    public VarDeclaration visitInitvarboolean(ArrayOperationsParser.InitvarbooleanContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;
        boolean value = Boolean.parseBoolean(ctx.BOOLEAN().getText());

        if (symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' already declared (" + line + ", " + col + ")");
        } else {
            symbolTable.put(id, new Variable(id, "boolean", value));
        }
        return new VarDeclaration("boolean", id, value);
    }


}