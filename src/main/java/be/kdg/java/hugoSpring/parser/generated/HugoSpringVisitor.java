// Generated from HugoSpring.g4 by ANTLR 4.13.2
package be.kdg.java.hugoSpring.parser.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HugoSpringParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HugoSpringVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HugoSpringParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(HugoSpringParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModelProperty}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModelProperty(HugoSpringParser.ModelPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModelBase}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModelBase(HugoSpringParser.ModelBaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link HugoSpringParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(HugoSpringParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HugoSpringParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(HugoSpringParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HugoSpringParser#text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText(HugoSpringParser.TextContext ctx);
}