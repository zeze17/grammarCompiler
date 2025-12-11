// Generated from D:/USUARIO/Documents/zeze/UTS/9 semestre/copiladores/ant/antlr-demo/src/main/antlr4/MyLang.g4 by ANTLR 4.13.2

package org.example;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MyLangParser}.
 */
public interface MyLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MyLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MyLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MyLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#statements}.
	 * @param ctx the parse tree
	 */
	void enterStatements(MyLangParser.StatementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#statements}.
	 * @param ctx the parse tree
	 */
	void exitStatements(MyLangParser.StatementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(MyLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(MyLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(MyLangParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(MyLangParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(MyLangParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(MyLangParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#assign}.
	 * @param ctx the parse tree
	 */
	void enterAssign(MyLangParser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#assign}.
	 * @param ctx the parse tree
	 */
	void exitAssign(MyLangParser.AssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(MyLangParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(MyLangParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(MyLangParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(MyLangParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(MyLangParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(MyLangParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(MyLangParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(MyLangParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyLangParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(MyLangParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyLangParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(MyLangParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicOr}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterLogicOr(MyLangParser.LogicOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicOr}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitLogicOr(MyLangParser.LogicOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulDiv}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDiv(MyLangParser.MulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulDiv}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDiv(MyLangParser.MulDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(MyLangParser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(MyLangParser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterParens(MyLangParser.ParensContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitParens(MyLangParser.ParensContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterRelational(MyLangParser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitRelational(MyLangParser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Double}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterDouble(MyLangParser.DoubleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Double}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitDouble(MyLangParser.DoubleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Unary}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterUnary(MyLangParser.UnaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Unary}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitUnary(MyLangParser.UnaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Int}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterInt(MyLangParser.IntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Int}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitInt(MyLangParser.IntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Str}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterStr(MyLangParser.StrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Str}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitStr(MyLangParser.StrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BoolFalse}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBoolFalse(MyLangParser.BoolFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BoolFalse}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBoolFalse(MyLangParser.BoolFalseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Id}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterId(MyLangParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Id}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitId(MyLangParser.IdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Equality}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterEquality(MyLangParser.EqualityContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Equality}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitEquality(MyLangParser.EqualityContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicAnd}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterLogicAnd(MyLangParser.LogicAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicAnd}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitLogicAnd(MyLangParser.LogicAndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BoolTrue}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBoolTrue(MyLangParser.BoolTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BoolTrue}
	 * labeled alternative in {@link MyLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBoolTrue(MyLangParser.BoolTrueContext ctx);
}