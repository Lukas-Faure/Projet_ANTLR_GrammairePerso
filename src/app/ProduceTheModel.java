package app;
import antlr.ArrayOperationsLexer;
import antlr.ArrayOperationsParser;
import ParseTreeVisitors.AntlrToProgram;
import evaluation.MySyntaxErrorListener;
import model.Program;
import org.antlr.v4.runtime.*;
import utils.PrintTheModel;

import java.io.IOException;

public class ProduceTheModel {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: file name\n");
        } else {
            String fileName = args[0];
            ArrayOperationsParser parser = getParser(fileName);
            // tell ANTLR to build a parse tree
            // parse from the start synbol 'prog'
            ArrayOperationsParser.ProgramContext parseTree = parser.program();

            // parsing may have found syntactic error, which is bad!
            // only go ahead if there is no syntax error detected by the parser
            if (MySyntaxErrorListener.hasError) {
                /* let the syntax error be reported */

            } else {  // the program has no syntax error, may be semantic ones
                // create a visitor for converting the parse tree into a Program/Expression Model object
                AntlrToProgram progVisitor = new AntlrToProgram();
                Program progModel = progVisitor.visit(parseTree);
                // if there is no semantic error, interpret the model
                if (progVisitor.semanticErrors.isEmpty()) {
                    // display the model
                    System.out.println("The model printed using toString of the Model classes:");
                    System.out.println(progModel.instructions);
                    System.out.println("The model printed using a pretty print of the Model classes:");
                    PrintTheModel.printProg(progModel);
                } else {
                    // display the semantic errors
                    for (String err : progVisitor.semanticErrors) {
                        System.out.println(err);
                    }
                }
            }
        }
    }

    // helper method, the same for every grammar
    /*
     * Here the type of parser and lexer are specific to the
     * grammar name Expr.g4
     */
    private static ArrayOperationsParser getParser(String fileName) {
        ArrayOperationsParser parser = null;

        try {
            CharStream input = CharStreams.fromFileName(fileName);
            ArrayOperationsLexer lexer = new ArrayOperationsLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            // parser initialisation
            parser = new ArrayOperationsParser(tokens);

            // Syntax error handling
            parser.removeErrorListeners();  // default listener
            parser.addErrorListener(new MySyntaxErrorListener());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return parser;
    }

}
