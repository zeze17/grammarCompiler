package org.example;

public class TacVisitor extends org.example.MyLangBaseVisitor<String> {

    private StringBuilder code = new StringBuilder();
    private int tempCount = 0;
    private int labelCount = 0;

    private String newTemp() {
        tempCount++;
        return "t" + tempCount;
    }

    private String newLabel() {
        labelCount++;
        return "L" + labelCount;
    }

    public String getCode() {
        return code.toString();
    }

    private void emit(String instruction) {
        code.append(instruction).append("\n");
    }

    /* ============================================================
       Visitors
    ============================================================ */

    @Override
    public String visitProgram(org.example.MyLangParser.ProgramContext ctx) {
        emit("// --- Inicio del Programa ---");
        visit(ctx.statements());
        emit("// --- Fin del Programa ---");
        return null;
    }

    @Override
    public String visitVarDecl(org.example.MyLangParser.VarDeclContext ctx) {
        String name = ctx.ID().getText();
        String exprVal = visit(ctx.expr()); // Obtiene 't1' o '5' o 'variable'

        // Genera: x = t1
        emit(name + " = " + exprVal);
        return null;
    }

    @Override
    public String visitAssign(org.example.MyLangParser.AssignContext ctx) {
        String name = ctx.ID().getText();
        String exprVal = visit(ctx.expr());

        // Genera: x = t2
        emit(name + " = " + exprVal);
        return null;
    }

    @Override
    public String visitPrintStmt(org.example.MyLangParser.PrintStmtContext ctx) {
        String val = visit(ctx.expr());
        emit("print " + val);
        return null;
    }

    /* ============================================================
       Operaciones Aritméticas (El corazón del TAC)
       Transformamos operaciones complejas en simples: t = a op b
    ============================================================ */

    @Override
    public String visitMulDiv(org.example.MyLangParser.MulDivContext ctx) {
        String left = visit(ctx.expr(0));  // Recursión: obtén la dirección del hijo izq
        String right = visit(ctx.expr(1)); // Recursión: obtén la dirección del hijo der
        String op = ctx.op.getText();

        String temp = newTemp(); // Crea t1
        emit(temp + " = " + left + " " + op + " " + right); // t1 = a * b

        return temp; // Retorna 't1' para que quien lo llamó lo use
    }

    @Override
    public String visitAddSub(org.example.MyLangParser.AddSubContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        String temp = newTemp();
        emit(temp + " = " + left + " " + op + " " + right);

        return temp;
    }

    // Comparaciones (Generan temporales booleanos o saltos condicionales)
    // Para simplificar, aquí generamos un temporal como si fuera una variable
    @Override
    public String visitRelational(org.example.MyLangParser.RelationalContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        String temp = newTemp();
        emit(temp + " = " + left + " " + op + " " + right);
        return temp;
    }

    @Override
    public String visitEquality(org.example.MyLangParser.EqualityContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        String temp = newTemp();
        emit(temp + " = " + left + " " + op + " " + right);
        return temp;
    }

    /* ============================================================
       Control Flow (Saltos y Etiquetas)
    ============================================================ */

    @Override
    public String visitIfStmt(org.example.MyLangParser.IfStmtContext ctx) {
        /*
          Nueva Estructura (Lógica Positiva):
             cond = ...
             if cond goto L_TRUE   <-- Salto positivo
             goto L_FALSE          <-- Si no cumple, va al else
          L_TRUE:
             ...cuerpo true...
             goto L_END
          L_FALSE:
             ...cuerpo else...
          L_END:
         */

        String condTemp = visit(ctx.expr());
        String labelTrue = newLabel();
        String labelFalse = newLabel();
        String labelEnd = newLabel();

        // 1. Si es VERDADERO, salta explícitamente a la etiqueta True
        emit("if " + condTemp + " goto " + labelTrue);

        // 2. Si no saltó, significa que es falso, así que vamos al Else
        emit("goto " + labelFalse);

        // 3. Definir etiqueta True y su contenido
        emit("label " + labelTrue);
        visit(ctx.block(0));
        emit("goto " + labelEnd); // Al terminar el if, saltar al final

        // 4. Definir etiqueta False (Else) y su contenido
        emit("label " + labelFalse);
        if (ctx.block(1) != null) {
            visit(ctx.block(1));
        }

        // 5. Etiqueta de fin
        emit("label " + labelEnd);
        return null;
    }

    @Override
    public String visitWhileStmt(org.example.MyLangParser.WhileStmtContext ctx) {
        String labelStart = newLabel();
        String labelBody = newLabel();
        String labelEnd = newLabel();

        emit("label " + labelStart);
        String condTemp = visit(ctx.expr());

        // Lógica Positiva: Si es verdad, entra al cuerpo
        emit("if " + condTemp + " goto " + labelBody);

        // Si no, salte al final
        emit("goto " + labelEnd);

        emit("label " + labelBody);
        visit(ctx.block());
        emit("goto " + labelStart); // Regresa arriba

        emit("label " + labelEnd);

        return null;
    }

    /* ============================================================
       Valores Base (Las hojas del árbol)
    ============================================================ */

    @Override public String visitInt(org.example.MyLangParser.IntContext ctx) { return ctx.getText(); }
    @Override public String visitDouble(org.example.MyLangParser.DoubleContext ctx) { return ctx.getText(); }
    @Override public String visitId(org.example.MyLangParser.IdContext ctx) { return ctx.getText(); }
    @Override public String visitStr(org.example.MyLangParser.StrContext ctx) { return ctx.getText(); } // Retorna "hola"
    @Override public String visitBoolTrue(org.example.MyLangParser.BoolTrueContext ctx) { return "true"; }
    @Override public String visitBoolFalse(org.example.MyLangParser.BoolFalseContext ctx) { return "false"; }

    @Override
    public String visitParens(org.example.MyLangParser.ParensContext ctx) {
        return visit(ctx.expr()); // Simplemente pasa el valor de adentro
    }
}