package org.example;

import java.util.*;

public class LlvmVisitor extends org.example.MyLangBaseVisitor<String> {

    private StringBuilder code = new StringBuilder();
    private StringBuilder stringConstants = new StringBuilder();
    private Map<String, String> stringMap = new HashMap<>();

    private int tempCount = 0;
    private int labelCount = 0;
    private int strCount = 0;

    private String newTemp() {
        tempCount++;
        return "%t" + tempCount;
    }

    private String newLabel() {
        labelCount++;
        return "L" + labelCount;
    }

    private void emit(String instruction) {
        code.append("  ").append(instruction).append("\n");
    }

    public String getCode() {
        // Cabecera estándar de LLVM
        String header = "; --- Inicio LLVM IR ---\n" +
                "declare i32 @printf(i8*, ...)\n" +
                "@.strInt = private unnamed_addr constant [4 x i8] c\"%d\\0A\\00\"\n" +
                "@.strNL = private unnamed_addr constant [2 x i8] c\"\\0A\\00\"\n";

        // Agregar constantes de string encontradas en el código
        return header + stringConstants.toString() + "\n" +
                "define i32 @main() {\n" +
                code.toString() +
                "  ret i32 0\n" +
                "}\n";
    }

    /* ============================================================
       VISITORS
    ============================================================ */

    @Override
    public String visitProgram(org.example.MyLangParser.ProgramContext ctx) {
        visit(ctx.statements());
        return null;
    }

    @Override
    public String visitStatements(org.example.MyLangParser.StatementsContext ctx) {
        for (org.example.MyLangParser.StatementContext stmt : ctx.statement()) {
            visit(stmt);
        }
        return null;
    }

    @Override
    public String visitBlock(org.example.MyLangParser.BlockContext ctx) {
        visit(ctx.statements());
        return null;
    }

    /* ============================================================
       VARIABLES (Alloc, Store, Load)
    ============================================================ */

    @Override
    public String visitVarDecl(org.example.MyLangParser.VarDeclContext ctx) {
        String name = "%" + ctx.ID().getText(); // Las variables locales llevan %

        // 1. Reservar memoria (alloca i32)
        emit(name + " = alloca i32");

        // 2. Calcular valor y guardar (store)
        String val = visit(ctx.expr());
        emit("store i32 " + val + ", i32* " + name);

        return null;
    }

    @Override
    public String visitAssign(org.example.MyLangParser.AssignContext ctx) {
        String name = "%" + ctx.ID().getText();
        String val = visit(ctx.expr());
        emit("store i32 " + val + ", i32* " + name);
        return null;
    }

    /* ============================================================
       ID y LITERALES
       Cuando usamos una variable, primero hay que cargarla de memoria (load)
    ============================================================ */

    @Override
    public String visitId(org.example.MyLangParser.IdContext ctx) {
        String varName = "%" + ctx.ID().getText();
        String temp = newTemp();
        emit(temp + " = load i32, i32* " + varName);
        return temp;
    }

    @Override
    public String visitInt(org.example.MyLangParser.IntContext ctx) {
        return ctx.getText(); // Retorna el número directo "58"
    }

    // Manejo de Strings como constantes globales
    @Override
    public String visitStr(org.example.MyLangParser.StrContext ctx) {
        String rawText = ctx.getText(); // "Es par" (con comillas)

        if (!stringMap.containsKey(rawText)) {
            strCount++;
            String varName = "@.str" + strCount;
            // Cálculo de longitud para LLVM: [N x i8]
            int length = rawText.length() - 2 + 1; // -2 por comillas, +1 por caracter nulo \00
            String content = rawText.substring(1, rawText.length()-1) + "\\00";

            stringConstants.append(varName + " = private unnamed_addr constant [" + length + " x i8] c\"" + content + "\"\n");
            stringMap.put(rawText, varName + " " + length); // Guardamos nombre y longitud
        }

        return stringMap.get(rawText); // Retorna "@.str1 7"
    }

    /* ============================================================
       PRINT
    ============================================================ */

    @Override
    public String visitPrintStmt(org.example.MyLangParser.PrintStmtContext ctx) {
        String val = visit(ctx.expr());

        if (val.startsWith("@")) {
            // Es un String (@.str1 7)
            String[] parts = val.split(" ");
            String ptr = parts[0];
            String len = parts[1];
            emit("call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([" + len + " x i8], [" + len + " x i8]* " + ptr + ", i32 0, i32 0))");
            emit("call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([2 x i8], [2 x i8]* @.strNL, i32 0, i32 0))"); // Salto linea
        } else {
            // Es un Entero
            emit("call i32 (i8*, ...) @printf(i8* getelementptr inbounds ([4 x i8], [4 x i8]* @.strInt, i32 0, i32 0), i32 " + val + ")");
        }
        return null;
    }

    /* ============================================================
       OPERACIONES ARITMÉTICAS
    ============================================================ */

    @Override
    public String visitMulDiv(org.example.MyLangParser.MulDivContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();
        String temp = newTemp();

        switch (op) {
            case "*": emit(temp + " = mul i32 " + left + ", " + right); break;
            case "/": emit(temp + " = sdiv i32 " + left + ", " + right); break;
            case "%": emit(temp + " = srem i32 " + left + ", " + right); break; // Modulo con signo
        }
        return temp;
    }

    @Override
    public String visitAddSub(org.example.MyLangParser.AddSubContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();
        String temp = newTemp();

        if (op.equals("+")) emit(temp + " = add i32 " + left + ", " + right);
        else emit(temp + " = sub i32 " + left + ", " + right);

        return temp;
    }

    /* ============================================================
       NUEVO: Operadores Relacionales y Lógicos (Para Prob. 18)
    ============================================================ */

    @Override
    public String visitRelational(org.example.MyLangParser.RelationalContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();
        String temp = newTemp();

        // icmp sge = signed greater or equal (>=)
        // icmp sle = signed less or equal (<=)
        switch (op) {
            case ">":  emit(temp + " = icmp sgt i32 " + left + ", " + right); break;
            case "<":  emit(temp + " = icmp slt i32 " + left + ", " + right); break;
            case ">=": emit(temp + " = icmp sge i32 " + left + ", " + right); break;
            case "<=": emit(temp + " = icmp sle i32 " + left + ", " + right); break;
        }
        return temp; // Retorna un tipo i1 (booleano)
    }

    @Override
    public String visitLogicAnd(org.example.MyLangParser.LogicAndContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String temp = newTemp();
        // Instrucción 'and' bit a bit para booleanos (i1)
        emit(temp + " = and i1 " + left + ", " + right);
        return temp;
    }

    @Override
    public String visitLogicOr(org.example.MyLangParser.LogicOrContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String temp = newTemp();
        emit(temp + " = or i1 " + left + ", " + right);
        return temp;
    }
    @Override
    public String visitEquality(org.example.MyLangParser.EqualityContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();
        String temp = newTemp();

        // icmp eq = integer compare equal
        if (op.equals("==")) emit(temp + " = icmp eq i32 " + left + ", " + right);
        else emit(temp + " = icmp ne i32 " + left + ", " + right);

        return temp;
    }

    /* ============================================================
       CONTROL FLOW (IF POSITIVO)
    ============================================================ */

    @Override
    public String visitIfStmt(org.example.MyLangParser.IfStmtContext ctx) {
        String cond = visit(ctx.expr());

        String labelTrue = newLabel();
        String labelFalse = newLabel();
        String labelEnd = newLabel();

        // br i1 %cond, label %True, label %False
        emit("br i1 " + cond + ", label %" + labelTrue + ", label %" + labelFalse);

        // TRUE BLOCK
        emit(labelTrue + ":"); // Etiqueta en LLVM lleva :
        visit(ctx.block(0));
        emit("br label %" + labelEnd);

        // FALSE BLOCK
        emit(labelFalse + ":");
        if (ctx.block(1) != null) {
            visit(ctx.block(1));
        }
        emit("br label %" + labelEnd);

        // END BLOCK
        emit(labelEnd + ":");
        return null;
    }
}