package EvaluationWithVisitor;

import model.*;

public interface ArrayOperationsEvaluationVisitor<R> {
    R visit(Program program);
    R visit(Sum sum);
    R visit(Prod prod);
    R visit(Min min);
    R visit(Max max);
    R visit(Sort sort);
    R visit(VarDeclaration varDecl);
    R visit(Affectation affectation);
    R visit(VarOut varOut);
    R visit(SecondMin secondMin);
    R visit(SecondMax secondMax);
    R visit(Median median);
    R visit(Union union);
    R visit(Intersection intersection);
    R visit(Difference difference);
    R visit(NbValSup nbValSup);
    R visit(Mean mean);
    R visit(IsEmpty isEmpty);
    R visit(MapOp mapOp);
    R visit(ReadArray readArray);
    R visit(ReadAnonArray readAnonArray);
    R visit(ReadAnonInt readAnonInt);
    R visit(IfStatement ifStatement);
}