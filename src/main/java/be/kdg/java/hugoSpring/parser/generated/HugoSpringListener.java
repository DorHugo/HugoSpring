// Generated from HugoSpring.g4 by ANTLR 4.13.2
package be.kdg.java.hugoSpring.parser.generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HugoSpringParser}.
 */
public interface HugoSpringListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HugoSpringParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(HugoSpringParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link HugoSpringParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(HugoSpringParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ModelProperty}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterModelProperty(HugoSpringParser.ModelPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ModelProperty}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitModelProperty(HugoSpringParser.ModelPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ModelBase}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterModelBase(HugoSpringParser.ModelBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ModelBase}
	 * labeled alternative in {@link HugoSpringParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitModelBase(HugoSpringParser.ModelBaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link HugoSpringParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(HugoSpringParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HugoSpringParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(HugoSpringParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HugoSpringParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(HugoSpringParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HugoSpringParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(HugoSpringParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HugoSpringParser#text}.
	 * @param ctx the parse tree
	 */
	void enterText(HugoSpringParser.TextContext ctx);
	/**
	 * Exit a parse tree produced by {@link HugoSpringParser#text}.
	 * @param ctx the parse tree
	 */
	void exitText(HugoSpringParser.TextContext ctx);
}