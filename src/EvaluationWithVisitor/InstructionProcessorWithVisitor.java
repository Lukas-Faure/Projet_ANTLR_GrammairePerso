package EvaluationWithVisitor;

import evaluation.Variable;
import model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import java.util.List;
import java.util.stream.Collectors;

public class InstructionProcessorWithVisitor implements ArrayOperationsEvaluationVisitor<Object> {

    public HashMap<String, Variable> symbolTable;

    public InstructionProcessorWithVisitor(HashMap<String, Variable> symbolTable) {
        this.symbolTable = symbolTable;
    }

    @Override
    public Object visit(Program program) {
        System.out.println("Symbol Table after parsing:");
        printSymbolTable();
        System.out.println("------------------------");

        for (Instruction instr : program.instructions) {
            instr.accept(this);
        }

        System.out.println("------------------------");
        System.out.println("Symbol Table after interpretation:");
        printSymbolTable();
        return null;
    }

    private void printSymbolTable() {
        System.out.print("{");
        for (String key : symbolTable.keySet()) {
            System.out.print(key + "=" + symbolTable.get(key).toString());
        }
        System.out.println("}");
    }

    @Override
    public Object visit(VarDeclaration varDecl) {
        String id = varDecl.getId();
        Variable var = symbolTable.get(id);
        System.out.println(var.getType() + " " + id + " = " + var.getValue() + " is " + var.getType() + " value : " + var.getValue());
        return null;
    }

    @Override
    public Object visit(Affectation affectation) {
        String id = affectation.getId();
        Object operation = affectation.getValue();

        Object evalResult;

        if (operation instanceof Instruction) {
            // C'est une opération donc on l'évalu
            evalResult = ((Instruction) operation).accept(this);
        } else {
            // C'est une valeur en brute donc on la recupère
            evalResult = operation;
        }

        Variable var = symbolTable.get(id);
        if (var != null) {
            var.setValue(evalResult);
            System.out.println(id + " = " + operation.toString() + " is " + evalResult);
        }
        return evalResult;
    }

    @Override
    public Object visit(VarOut varOut) {
        String id = varOut.getId();
        Variable var = symbolTable.get(id);
        if (var != null) {
            System.out.println(id + " is " + var.getValue());
        }
        return null;
    }

    @Override
    public Object visit(SecondMin secondMin) {
        ArrayList<Integer> data = secondMin.getData();
        if (data.isEmpty()) return 0;

        // On enlève les doublons et on trie
        List<Integer> distinctSorted = data.stream().distinct().sorted().collect(Collectors.toList());

        // Si on a au moins 2 éléments diff alors on prend le 2e sinon le 1er
        return distinctSorted.size() > 1 ? distinctSorted.get(1) : distinctSorted.get(0);
    }

    @Override
    public Object visit(SecondMax secondMax) {
        ArrayList<Integer> data = secondMax.getData();
        if (data.isEmpty()) return 0;

        // On enlève les doublons et on trie
        List<Integer> distinctSorted = data.stream().distinct().sorted().collect(Collectors.toList());

        // Si on a au moins 2 éléments diff alors on prend le 2e sinon le 1er
        return distinctSorted.size() > 1 ? distinctSorted.get(distinctSorted.size() - 2) : distinctSorted.get(0);
    }

    @Override
    public Object visit(Median median) {
        ArrayList<Integer> data = new ArrayList<>(median.getData());
        if (data.isEmpty()) return 0;

        Collections.sort(data);
        int mid = data.size() / 2;

        // Si pair on fait la moyenne des deux du milieu sinon on prend au milieu
        if (data.size() % 2 == 0) {
            return (data.get(mid - 1) + data.get(mid)) / 2;
        } else {
            return data.get(mid);
        }
    }

    @Override
    public Object visit(Sum sum) {
        int result = 0;
        for (int val : sum.getData()) result += val;
        return result;
    }

    @Override
    public Object visit(Prod prod) {
        int result = 1;
        for (int val : prod.getData()) result *= val;
        return result;
    }

    @Override
    public Object visit(Min min) {
        return Collections.min(min.getData());
    }

    @Override
    public Object visit(Max max) {
        return Collections.max(max.getData());
    }

    @Override
    public Object visit(Sort sort) {
        ArrayList<Integer> sortedList = new ArrayList<>(sort.getData());
        Collections.sort(sortedList);
        return sortedList;
    }

    @Override
    public Object visit(Union union) {
        ArrayList<Integer> result = new ArrayList<>(union.getLeftData());
        result.addAll(union.getRightData());
        // L'union regroupe donc on enleve les doublon et on trie
        return result.stream().distinct().sorted().collect(Collectors.toList());
    }

    @Override
    public Object visit(Intersection intersection) {
        ArrayList<Integer> left = intersection.getLeftData();
        ArrayList<Integer> right = intersection.getRightData();
        // Intersection garde seulement les elems présents dans les deux array
        return left.stream().filter(right::contains).distinct().sorted().collect(Collectors.toList());
    }

    @Override
    public Object visit(Difference difference) {
        ArrayList<Integer> left = difference.getLeftData();
        ArrayList<Integer> right = difference.getRightData();
        // Différence garde les elems de la 1ere array et qui sont pas dans la 2e
        return left.stream().filter(e -> !right.contains(e)).distinct().sorted().collect(Collectors.toList());
    }

    @Override
    public Object visit(NbValSup nbValSup) {
        int threshold = nbValSup.getScalarData();
        ArrayList<Integer> data = nbValSup.getArrayData();

        // On compte les valeurs > au seuil
        long count = data.stream().filter(val -> val > threshold).count();
        return (int) count;
    }

    @Override
    public Object visit(Mean mean) {
        ArrayList<Integer> data = mean.getData();
        if (data.isEmpty()) return 0.0f; // au cas où que le tableau soit vite

        float sum = 0;
        for (int val : data) {
            sum += val;
        }

        return sum / data.size();
    }

    @Override
    public Object visit(IsEmpty isEmpty) {
        ArrayList<Integer> data;

        if (isEmpty.getDataId() != null) {
            data = (ArrayList<Integer>) symbolTable.get(isEmpty.getDataId()).getValue();
        } else {
            data = isEmpty.getData();
        }
        return data == null || data.isEmpty();
    }

    @Override
    public Object visit(MapOp mapOp) {
        String op = mapOp.getOperator();
        int scalar = mapOp.getScalarData();
        ArrayList<Integer> data = mapOp.getArrayData();
        ArrayList<Integer> result = new ArrayList<>();

        for (int val : data) {
            switch (op) {
                case "add": result.add(val + scalar); break;
                case "sub": result.add(val - scalar); break;
                case "mul": result.add(val * scalar); break;
                case "div":
                    // Au cas où pour éviter une division par 0
                    result.add(scalar != 0 ? val / scalar : 0);
                    break;
            }
        }
        return result;
    }

    @Override
    public Object visit(ReadArray readArray) {
        int length = readArray.getLength();
        String id = readArray.getTargetId();
        ArrayList<Integer> data = new ArrayList<>();

        // Pour lire des entrées utilisateurs
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println(">>> Saisie interactive demandée pour le tableau '" + id + "' (" + length + " éléments attendus) <<<");

        while (data.size() < length) {
            System.out.print("Entrez l'élément " + (data.size() + 1) + "/" + length + " : ");

            // Dynamic type checking
            // On vérifie que l'utilisateur a bien tapé un entier et pas n'importe quoi
            if (scanner.hasNextInt()) {
                data.add(scanner.nextInt());
            } else {
                String badInput = scanner.next(); // On vide la mauvaise entrée et on lui dit que c'est pas bien
                System.out.println("ERREUR DE TYPE : '" + badInput + "' n'est pas un entier ! Veuillez réessayer.");
            }
        }

        // On met à jour la table des symboles
        symbolTable.get(id).setValue(data);
        System.out.println(id + " a été initialisé avec succès : " + data);

        return null;
    }

    @Override
    public Object visit(ReadAnonArray op) {
        int length = 0;
        if (op.getLengthId() != null) {
            length = (int) symbolTable.get(op.getLengthId()).getValue();
        } else {
            length = op.getLength();
        }

        ArrayList<Integer> data = new ArrayList<>();
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println(">>> Saisie d'un tableau anonyme (" + length + " éléments attendus) <<<");

        while (data.size() < length) {
            System.out.print("Entrez l'élément " + (data.size() + 1) + "/" + length + " : ");
            if (scanner.hasNextInt()) {
                data.add(scanner.nextInt());
            } else {
                System.out.println("ERREUR DE TYPE : '" + scanner.next() + "' n'est pas un entier !");
            }
        }
        return data;
    }

    @Override
    public Object visit(ReadAnonInt op) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print(">>> Saisie d'un entier anonyme : ");

        while (!scanner.hasNextInt()) {
            System.out.print("ERREUR : '" + scanner.next() + "' n'est pas un entier ! Réessayez : ");
        }
        return scanner.nextInt();
    }

    @Override
    public Object visit(IfStatement ifStmt) {
        boolean conditionResult = false;

        Object condition = ifStmt.getCondition();
        if (condition instanceof String) {
            // ID
            conditionResult = (boolean) symbolTable.get((String) condition).getValue();
        } else if (condition instanceof Instruction) {
            // OP
            conditionResult = (boolean) ((Instruction) condition).accept(this);
        }

        // Executer le bloc if else
        if (conditionResult) {
            System.out.println(">>> Condition vraie : exécution du bloc");
            for (Instruction instr : ifStmt.getThenBlock()) {
                instr.accept(this);
            }
        } else {
            if (!ifStmt.getElseBlock().isEmpty()) {
                System.out.println(">>> Condition fausse : exécution du bloc ELSE");
                for (Instruction instr : ifStmt.getElseBlock()) {
                    instr.accept(this);
                }
            } else {
                System.out.println(">>> Condition fausse : pas de bloc ELSE à exécuter");
            }
        }

        return null;
    }
}