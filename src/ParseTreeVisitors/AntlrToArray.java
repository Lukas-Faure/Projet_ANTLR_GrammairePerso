package ParseTreeVisitors;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import java.util.ArrayList;

public class AntlrToArray extends ArrayOperationsBaseVisitor<ArrayList<Integer>> {

    @Override
    public ArrayList<Integer> visitArray(ArrayOperationsParser.ArrayContext ctx) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < ctx.INT().size(); i++) {
            int value = Integer.parseInt(ctx.INT(i).getText());
            list.add(value);
        }

        return list;
    }
}