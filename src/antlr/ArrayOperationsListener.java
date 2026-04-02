// Generated from /home/lukas/ecole/semestre6/analyse syntaxique/Faure-Lukas-Grammar/src/antlr/ArrayOperations.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ArrayOperationsParser}.
 */
public interface ArrayOperationsListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(ArrayOperationsParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(ArrayOperationsParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleopinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterSimpleopinstruction(ArrayOperationsParser.SimpleopinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleopinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitSimpleopinstruction(ArrayOperationsParser.SimpleopinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vardeclinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterVardeclinstruction(ArrayOperationsParser.VardeclinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vardeclinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitVardeclinstruction(ArrayOperationsParser.VardeclinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectationinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterAffectationinstruction(ArrayOperationsParser.AffectationinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectationinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitAffectationinstruction(ArrayOperationsParser.AffectationinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varoutinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterVaroutinstruction(ArrayOperationsParser.VaroutinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varoutinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitVaroutinstruction(ArrayOperationsParser.VaroutinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code readarrayinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterReadarrayinstruction(ArrayOperationsParser.ReadarrayinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code readarrayinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitReadarrayinstruction(ArrayOperationsParser.ReadarrayinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ifinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterIfinstruction(ArrayOperationsParser.IfinstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ifinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitIfinstruction(ArrayOperationsParser.IfinstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code sum}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterSum(ArrayOperationsParser.SumContext ctx);
	/**
	 * Exit a parse tree produced by the {@code sum}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitSum(ArrayOperationsParser.SumContext ctx);
	/**
	 * Enter a parse tree produced by the {@code prod}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterProd(ArrayOperationsParser.ProdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code prod}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitProd(ArrayOperationsParser.ProdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code max}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterMax(ArrayOperationsParser.MaxContext ctx);
	/**
	 * Exit a parse tree produced by the {@code max}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitMax(ArrayOperationsParser.MaxContext ctx);
	/**
	 * Enter a parse tree produced by the {@code min}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterMin(ArrayOperationsParser.MinContext ctx);
	/**
	 * Exit a parse tree produced by the {@code min}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitMin(ArrayOperationsParser.MinContext ctx);
	/**
	 * Enter a parse tree produced by the {@code sort}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterSort(ArrayOperationsParser.SortContext ctx);
	/**
	 * Exit a parse tree produced by the {@code sort}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitSort(ArrayOperationsParser.SortContext ctx);
	/**
	 * Enter a parse tree produced by the {@code secondmin}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterSecondmin(ArrayOperationsParser.SecondminContext ctx);
	/**
	 * Exit a parse tree produced by the {@code secondmin}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitSecondmin(ArrayOperationsParser.SecondminContext ctx);
	/**
	 * Enter a parse tree produced by the {@code secondmax}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterSecondmax(ArrayOperationsParser.SecondmaxContext ctx);
	/**
	 * Exit a parse tree produced by the {@code secondmax}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitSecondmax(ArrayOperationsParser.SecondmaxContext ctx);
	/**
	 * Enter a parse tree produced by the {@code median}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterMedian(ArrayOperationsParser.MedianContext ctx);
	/**
	 * Exit a parse tree produced by the {@code median}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitMedian(ArrayOperationsParser.MedianContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mean}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterMean(ArrayOperationsParser.MeanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mean}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitMean(ArrayOperationsParser.MeanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code isempty}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void enterIsempty(ArrayOperationsParser.IsemptyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code isempty}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 */
	void exitIsempty(ArrayOperationsParser.IsemptyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterVararray(ArrayOperationsParser.VararrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitVararray(ArrayOperationsParser.VararrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code initvararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterInitvararray(ArrayOperationsParser.InitvararrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code initvararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitInitvararray(ArrayOperationsParser.InitvararrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterVarint(ArrayOperationsParser.VarintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitVarint(ArrayOperationsParser.VarintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code initvarint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterInitvarint(ArrayOperationsParser.InitvarintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code initvarint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitInitvarint(ArrayOperationsParser.InitvarintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterVarreal(ArrayOperationsParser.VarrealContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitVarreal(ArrayOperationsParser.VarrealContext ctx);
	/**
	 * Enter a parse tree produced by the {@code initvarreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterInitvarreal(ArrayOperationsParser.InitvarrealContext ctx);
	/**
	 * Exit a parse tree produced by the {@code initvarreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitInitvarreal(ArrayOperationsParser.InitvarrealContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterVarboolean(ArrayOperationsParser.VarbooleanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitVarboolean(ArrayOperationsParser.VarbooleanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code initvarboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void enterInitvarboolean(ArrayOperationsParser.InitvarbooleanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code initvarboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 */
	void exitInitvarboolean(ArrayOperationsParser.InitvarbooleanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectsimpleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectsimpleop(ArrayOperationsParser.AffectsimpleopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectsimpleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectsimpleop(ArrayOperationsParser.AffectsimpleopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectdoubleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectdoubleop(ArrayOperationsParser.AffectdoubleopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectdoubleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectdoubleop(ArrayOperationsParser.AffectdoubleopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectintarrayop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectintarrayop(ArrayOperationsParser.AffectintarrayopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectintarrayop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectintarrayop(ArrayOperationsParser.AffectintarrayopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectarray}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectarray(ArrayOperationsParser.AffectarrayContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectarray}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectarray(ArrayOperationsParser.AffectarrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectint}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectint(ArrayOperationsParser.AffectintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectint}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectint(ArrayOperationsParser.AffectintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectfloat}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectfloat(ArrayOperationsParser.AffectfloatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectfloat}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectfloat(ArrayOperationsParser.AffectfloatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectboolean}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectboolean(ArrayOperationsParser.AffectbooleanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectboolean}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectboolean(ArrayOperationsParser.AffectbooleanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectmapop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectmapop(ArrayOperationsParser.AffectmapopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectmapop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectmapop(ArrayOperationsParser.AffectmapopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code affectanoninput}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void enterAffectanoninput(ArrayOperationsParser.AffectanoninputContext ctx);
	/**
	 * Exit a parse tree produced by the {@code affectanoninput}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 */
	void exitAffectanoninput(ArrayOperationsParser.AffectanoninputContext ctx);
	/**
	 * Enter a parse tree produced by the {@code union}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void enterUnion(ArrayOperationsParser.UnionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code union}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void exitUnion(ArrayOperationsParser.UnionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code intersection}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void enterIntersection(ArrayOperationsParser.IntersectionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code intersection}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void exitIntersection(ArrayOperationsParser.IntersectionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code difference}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void enterDifference(ArrayOperationsParser.DifferenceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code difference}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 */
	void exitDifference(ArrayOperationsParser.DifferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#varout}.
	 * @param ctx the parse tree
	 */
	void enterVarout(ArrayOperationsParser.VaroutContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#varout}.
	 * @param ctx the parse tree
	 */
	void exitVarout(ArrayOperationsParser.VaroutContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#vector}.
	 * @param ctx the parse tree
	 */
	void enterVector(ArrayOperationsParser.VectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#vector}.
	 * @param ctx the parse tree
	 */
	void exitVector(ArrayOperationsParser.VectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#array}.
	 * @param ctx the parse tree
	 */
	void enterArray(ArrayOperationsParser.ArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#array}.
	 * @param ctx the parse tree
	 */
	void exitArray(ArrayOperationsParser.ArrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code nbvalsup}
	 * labeled alternative in {@link ArrayOperationsParser#intarrayop}.
	 * @param ctx the parse tree
	 */
	void enterNbvalsup(ArrayOperationsParser.NbvalsupContext ctx);
	/**
	 * Exit a parse tree produced by the {@code nbvalsup}
	 * labeled alternative in {@link ArrayOperationsParser#intarrayop}.
	 * @param ctx the parse tree
	 */
	void exitNbvalsup(ArrayOperationsParser.NbvalsupContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#scalar}.
	 * @param ctx the parse tree
	 */
	void enterScalar(ArrayOperationsParser.ScalarContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#scalar}.
	 * @param ctx the parse tree
	 */
	void exitScalar(ArrayOperationsParser.ScalarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mapOperation}
	 * labeled alternative in {@link ArrayOperationsParser#mapop}.
	 * @param ctx the parse tree
	 */
	void enterMapOperation(ArrayOperationsParser.MapOperationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mapOperation}
	 * labeled alternative in {@link ArrayOperationsParser#mapop}.
	 * @param ctx the parse tree
	 */
	void exitMapOperation(ArrayOperationsParser.MapOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#operation}.
	 * @param ctx the parse tree
	 */
	void enterOperation(ArrayOperationsParser.OperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#operation}.
	 * @param ctx the parse tree
	 */
	void exitOperation(ArrayOperationsParser.OperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#readarray}.
	 * @param ctx the parse tree
	 */
	void enterReadarray(ArrayOperationsParser.ReadarrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#readarray}.
	 * @param ctx the parse tree
	 */
	void exitReadarray(ArrayOperationsParser.ReadarrayContext ctx);
	/**
	 * Enter a parse tree produced by the {@code readAnonArrayOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 */
	void enterReadAnonArrayOp(ArrayOperationsParser.ReadAnonArrayOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code readAnonArrayOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 */
	void exitReadAnonArrayOp(ArrayOperationsParser.ReadAnonArrayOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code readAnonIntOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 */
	void enterReadAnonIntOp(ArrayOperationsParser.ReadAnonIntOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code readAnonIntOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 */
	void exitReadAnonIntOp(ArrayOperationsParser.ReadAnonIntOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(ArrayOperationsParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(ArrayOperationsParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(ArrayOperationsParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(ArrayOperationsParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayOperationsParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(ArrayOperationsParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayOperationsParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(ArrayOperationsParser.BlockContext ctx);
}