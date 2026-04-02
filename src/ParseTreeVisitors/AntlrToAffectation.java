package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluation.Variable;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToAffectation extends ArrayOperationsBaseVisitor<Affectation> {
    private List<String> semanticErrors;
    private HashMap<String, Variable> symbolTable;

    public AntlrToAffectation(List<String> semanticErrors, HashMap<String, Variable> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public Affectation visitAffectsimpleop(ArrayOperationsParser.AffectsimpleopContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);

        AntlrToSimpleOp opVisitor = new AntlrToSimpleOp(semanticErrors, symbolTable);
        SimpleOp op = opVisitor.visit(ctx.simpleop());

        String typeGauche = var.getType();
        String typeDroit = op.getResultType();

        if (!typeGauche.equals(typeDroit)) {
            semanticErrors.add("Error: variable '" + id + "' of type " + typeGauche + " and 'simpleOp " + op.toString() + "' of type " + typeDroit + ", hint:\ntypes should be the same! (" + line + ", " + col + ")");
        }

        return new Affectation(id, op);
    }

    @Override
    public Affectation visitAffectdoubleop(ArrayOperationsParser.AffectdoubleopContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);

        AntlrToDoubleOp opVisitor = new AntlrToDoubleOp(semanticErrors, symbolTable);
        DoubleOp op = opVisitor.visit(ctx.doubleop());

        String typeGauche = var.getType();
        String typeDroit = op.getResultType();

        if (!typeGauche.equals(typeDroit)) {
            semanticErrors.add("Error: variable '" + id + "' of type " + typeGauche + " and 'doubleOp " + op.toString() + "' of type " + typeDroit + ", hint:\ntypes should be the same! (" + line + ", " + col + ")");
        }

        return new Affectation(id, op);
    }

    @Override
    public Affectation visitAffectintarrayop(ArrayOperationsParser.AffectintarrayopContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);

        AntlrToIntArrayOp opVisitor = new AntlrToIntArrayOp(semanticErrors, symbolTable);
        IntArrayOp op = opVisitor.visit(ctx.intarrayop());

        String typeGauche = var.getType();
        String typeDroit = op.getResultType();

        if (!typeGauche.equals(typeDroit)) {
            semanticErrors.add("Error: variable '" + id + "' of type " + typeGauche + " and 'intarrayop " + op.toString() + "' of type " + typeDroit + ", hint:\ntypes should be the same! (" + line + ", " + col + ")");
        }

        return new Affectation(id, op);
    }

    @Override
    public Affectation visitAffectfloat(ArrayOperationsParser.AffectfloatContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);
        if (!"real".equals(var.getType())) {
            semanticErrors.add("Error: variable '" + id + "' is of type " + var.getType() + " but assigned a real value (" + line + ", " + col + ")");
        }

        float value = Float.parseFloat(ctx.FLOAT().getText());
        return new Affectation(id, value);
    }

    @Override
    public Affectation visitAffectboolean(ArrayOperationsParser.AffectbooleanContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);
        if (!"boolean".equals(var.getType())) {
            semanticErrors.add("Error: variable '" + id + "' is of type " + var.getType() + " but assigned a boolean value (" + line + ", " + col + ")");
        }

        boolean value = Boolean.parseBoolean(ctx.BOOLEAN().getText());
        return new Affectation(id, value);
    }

    @Override
    public Affectation visitAffectmapop(ArrayOperationsParser.AffectmapopContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);

        AntlrToMapOp opVisitor = new AntlrToMapOp(semanticErrors, symbolTable);
        MapOp op = opVisitor.visit(ctx.mapop());

        String typeGauche = var.getType();
        String typeDroit = op.getResultType();

        if (!typeGauche.equals(typeDroit)) {
            semanticErrors.add("Error: variable '" + id + "' of type " + typeGauche + " and 'mapop " + op + "' of type " + typeDroit + ", hint:\ntypes should be the same! (" + line + ", " + col + ")");
        }

        return new Affectation(id, op);
    }

    @Override
    public Affectation visitAffectanoninput(ArrayOperationsParser.AffectanoninputContext ctx) {
        String id = ctx.ID().getText();
        int line = ctx.ID().getSymbol().getLine();
        int col = ctx.ID().getSymbol().getCharPositionInLine() + 1;

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable '" + id + "' not declared (" + line + ", " + col + ")");
            return null;
        }

        Variable var = symbolTable.get(id);

        AntlrToAnonInput opVisitor = new AntlrToAnonInput(semanticErrors, symbolTable);
        Instruction op = opVisitor.visit(ctx.anoninput());

        String typeGauche = var.getType();
        String typeDroit = "";
        if (op instanceof model.ReadAnonArray) typeDroit = ((model.ReadAnonArray)op).getResultType();
        else if (op instanceof model.ReadAnonInt) typeDroit = ((model.ReadAnonInt)op).getResultType();

        if (!typeGauche.equals(typeDroit)) {
            semanticErrors.add("Error: variable '" + id + "' of type " + typeGauche + " and anonymous input of type " + typeDroit + " should be the same! (" + line + ", " + col + ")");
        }

        return new Affectation(id, op);
    }

    @Override
    public Affectation visitAffectarray(ArrayOperationsParser.AffectarrayContext ctx) {
        String id = ctx.ID().getText();

        if (!symbolTable.containsKey(id)) {
            return null;
        }

        // On récupère le tableau de la partie droite
        ArrayList<Integer> arrayData = new AntlrToArray().visit(ctx.array());

        return new Affectation(id, arrayData);
    }
}