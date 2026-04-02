package app;

import antlr.ArrayOperationsLexer;
import antlr.ArrayOperationsParser;
import ParseTreeVisitors.AntlrToProgram;
import evaluation.MySyntaxErrorListener;
import model.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import EvaluationWithVisitor.InstructionProcessorWithVisitor;

import java.io.IOException;

public class SimpleOpApp {

    public static void main(String[] args) {
        MySyntaxErrorListener.hasError = false;

        if (args.length != 1) {
            System.err.println("Usage: file name\n");
        } else {
            String fileName = args[0];
            ArrayOperationsParser parser = getParser(fileName);

            ParseTree parseTree = parser.program();

            if (!MySyntaxErrorListener.hasError) {
                AntlrToProgram progVisitor = new AntlrToProgram();
                Program progModel = progVisitor.visit(parseTree);

                // On vérifie les erreurs sémantiques AVANT d'interpréte
                if (progVisitor.semanticErrors.isEmpty()) {
                    InstructionProcessorWithVisitor interpreter = new InstructionProcessorWithVisitor(progVisitor.symbolTable);
                    interpreter.visit(progModel);
                } else {
                    System.out.println("** Semantic Errors **");
                    for (String err : progVisitor.semanticErrors) {
                        System.out.println(err);
                    }
                    System.out.println("** Semantic Errors **");
                }
            }
        }
    }

    private static ArrayOperationsParser getParser(String fileName) {
        ArrayOperationsParser parser = null;

        try {
            CharStream input = CharStreams.fromFileName(fileName);
            ArrayOperationsLexer lexer = new ArrayOperationsLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            parser = new ArrayOperationsParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new MySyntaxErrorListener());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return parser;
    }
}