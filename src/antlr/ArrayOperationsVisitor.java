// Generated from /home/lukas/ecole/semestre6/analyse syntaxique/Faure-Lukas-Grammar/src/antlr/ArrayOperations.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ArrayOperationsParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ArrayOperationsVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(ArrayOperationsParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleopinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleopinstruction(ArrayOperationsParser.SimpleopinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vardeclinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVardeclinstruction(ArrayOperationsParser.VardeclinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectationinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectationinstruction(ArrayOperationsParser.AffectationinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varoutinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVaroutinstruction(ArrayOperationsParser.VaroutinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code readarrayinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadarrayinstruction(ArrayOperationsParser.ReadarrayinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifinstruction}
	 * labeled alternative in {@link ArrayOperationsParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfinstruction(ArrayOperationsParser.IfinstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code sum}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSum(ArrayOperationsParser.SumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code prod}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProd(ArrayOperationsParser.ProdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code max}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMax(ArrayOperationsParser.MaxContext ctx);
	/**
	 * Visit a parse tree produced by the {@code min}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMin(ArrayOperationsParser.MinContext ctx);
	/**
	 * Visit a parse tree produced by the {@code sort}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSort(ArrayOperationsParser.SortContext ctx);
	/**
	 * Visit a parse tree produced by the {@code secondmin}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSecondmin(ArrayOperationsParser.SecondminContext ctx);
	/**
	 * Visit a parse tree produced by the {@code secondmax}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSecondmax(ArrayOperationsParser.SecondmaxContext ctx);
	/**
	 * Visit a parse tree produced by the {@code median}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMedian(ArrayOperationsParser.MedianContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mean}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMean(ArrayOperationsParser.MeanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code isempty}
	 * labeled alternative in {@link ArrayOperationsParser#simpleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIsempty(ArrayOperationsParser.IsemptyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVararray(ArrayOperationsParser.VararrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code initvararray}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInitvararray(ArrayOperationsParser.InitvararrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarint(ArrayOperationsParser.VarintContext ctx);
	/**
	 * Visit a parse tree produced by the {@code initvarint}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInitvarint(ArrayOperationsParser.InitvarintContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarreal(ArrayOperationsParser.VarrealContext ctx);
	/**
	 * Visit a parse tree produced by the {@code initvarreal}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInitvarreal(ArrayOperationsParser.InitvarrealContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarboolean(ArrayOperationsParser.VarbooleanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code initvarboolean}
	 * labeled alternative in {@link ArrayOperationsParser#vardecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInitvarboolean(ArrayOperationsParser.InitvarbooleanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectsimpleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectsimpleop(ArrayOperationsParser.AffectsimpleopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectdoubleop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectdoubleop(ArrayOperationsParser.AffectdoubleopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectintarrayop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectintarrayop(ArrayOperationsParser.AffectintarrayopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectarray}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectarray(ArrayOperationsParser.AffectarrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectint}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectint(ArrayOperationsParser.AffectintContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectfloat}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectfloat(ArrayOperationsParser.AffectfloatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectboolean}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectboolean(ArrayOperationsParser.AffectbooleanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectmapop}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectmapop(ArrayOperationsParser.AffectmapopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code affectanoninput}
	 * labeled alternative in {@link ArrayOperationsParser#affectation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAffectanoninput(ArrayOperationsParser.AffectanoninputContext ctx);
	/**
	 * Visit a parse tree produced by the {@code union}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnion(ArrayOperationsParser.UnionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code intersection}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntersection(ArrayOperationsParser.IntersectionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code difference}
	 * labeled alternative in {@link ArrayOperationsParser#doubleop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDifference(ArrayOperationsParser.DifferenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#varout}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarout(ArrayOperationsParser.VaroutContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#vector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVector(ArrayOperationsParser.VectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray(ArrayOperationsParser.ArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nbvalsup}
	 * labeled alternative in {@link ArrayOperationsParser#intarrayop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNbvalsup(ArrayOperationsParser.NbvalsupContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#scalar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScalar(ArrayOperationsParser.ScalarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mapOperation}
	 * labeled alternative in {@link ArrayOperationsParser#mapop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMapOperation(ArrayOperationsParser.MapOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#operation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperation(ArrayOperationsParser.OperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#readarray}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadarray(ArrayOperationsParser.ReadarrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code readAnonArrayOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadAnonArrayOp(ArrayOperationsParser.ReadAnonArrayOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code readAnonIntOp}
	 * labeled alternative in {@link ArrayOperationsParser#anoninput}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadAnonIntOp(ArrayOperationsParser.ReadAnonIntOpContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(ArrayOperationsParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(ArrayOperationsParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayOperationsParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(ArrayOperationsParser.BlockContext ctx);
}