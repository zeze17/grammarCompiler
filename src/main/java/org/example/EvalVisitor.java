package org.example;

import java.util.*;

public class EvalVisitor extends org.example.MyLangBaseVisitor<Object> {

    private final Deque<Map<String, Object>> scopes = new ArrayDeque<>();

    private int semanticErrors = 0;
    private boolean abortExecution = false;


    private Map<String, Object> currentScope() {
        return scopes.peek();
    }

    private Object lookupVariable(String name) {
        for (Map<String, Object> scope : scopes) {
            if (scope.containsKey(name)) {
                return scope.get(name);
            }
        }
        reportError("Variable no declarada '" + name + "'.");
        return 0;
    }

    private void assignVariable(String name, Object value) {
        for (Map<String, Object> scope : scopes) {
            if (scope.containsKey(name)) {
                scope.put(name, value);
                return;
            }
        }
        reportError("No se puede asignar a la variable no declarada '" + name + "'.");
    }

    private void reportError(String msg) {
        semanticErrors++;
        System.err.println("⚠️ Error Semántico: " + msg);
        abortExecution = true;
    }

    // Valida que el valor coincida con el tipo declarado (Int, String, etc.)
    private boolean checkType(String declaredType, Object value) {
        switch (declaredType) {
            case "Int": return value instanceof Integer;
            case "Double": return value instanceof Double || value instanceof Integer; // Int cabe en Double
            case "Boolean": return value instanceof Boolean;
            case "String": return value instanceof String;
            default: return false;
        }
    }

    /* ============================================================
       PROGRAM & STATEMENTS
    ============================================================ */

    @Override
    public Object visitProgram(org.example.MyLangParser.ProgramContext ctx) {
        scopes.push(new HashMap<>()); // Scope Global
        visit(ctx.statements());
        scopes.pop();

        System.out.println("\n------------------------------------------------");
        if (semanticErrors == 0) System.out.println("✅ Ejecución finalizada con éxito.");
        else System.out.println("⛔ Finalizado con " + semanticErrors + " errores.");
        System.out.println("------------------------------------------------");
        return null;
    }

    @Override
    public Object visitStatements(org.example.MyLangParser.StatementsContext ctx) {
        for (org.example.MyLangParser.StatementContext stmt : ctx.statement()) {
            if (abortExecution) break;
            visit(stmt);
        }
        return null;
    }

    @Override
    public Object visitBlock(org.example.MyLangParser.BlockContext ctx) {
        scopes.push(new HashMap<>()); // Nuevo Scope local
        visit(ctx.statements());
        scopes.pop();
        return null;
    }

    /* ============================================================
       DECLARACIONES Y ASIGNACIONES
    ============================================================ */

    @Override
    public Object visitVarDecl(org.example.MyLangParser.VarDeclContext ctx) {
        if (abortExecution) return null;

        String type = ctx.type().getText();
        String name = ctx.ID().getText();
        Object value = visit(ctx.expr());

        if (currentScope().containsKey(name)) {
            reportError("Variable '" + name + "' ya existe en este contexto.");
            return null;
        }

        // Conversión automática de Int a Double si es necesario
        if (type.equals("Double") && value instanceof Integer) {
            value = ((Integer) value).doubleValue();
        }

        if (!checkType(type, value)) {
            reportError("Tipo incompatible. Se esperaba " + type + " pero se obtuvo " + value.getClass().getSimpleName());
            return null;
        }

        currentScope().put(name, value);
        return null;
    }

    @Override
    public Object visitAssign(org.example.MyLangParser.AssignContext ctx) {
        if (abortExecution) return null;
        String name = ctx.ID().getText();
        Object value = visit(ctx.expr());

        // Aquí podrías agregar validación de tipos si guardaras el tipo de la variable en el mapa
        assignVariable(name, value);
        return null;
    }

    @Override
    public Object visitPrintStmt(org.example.MyLangParser.PrintStmtContext ctx) {
        if (abortExecution) return null;
        Object val = visit(ctx.expr());
        System.out.println(val);
        return null;
    }

    /* ============================================================
       CONTROL FLOW (IF, FOR, WHILE)
    ============================================================ */

    @Override
    public Object visitIfStmt(org.example.MyLangParser.IfStmtContext ctx) {
        if (abortExecution) return null;

        Object cond = visit(ctx.expr());
        if (!(cond instanceof Boolean)) {
            reportError("La condición del 'if' debe ser Booleana.");
            return null;
        }

        if ((Boolean) cond) {
            visit(ctx.block(0)); // Bloque True
        } else if (ctx.block(1) != null) {
            visit(ctx.block(1)); // Bloque Else (si existe)
        }
        return null;
    }

    @Override
    public Object visitWhileStmt(org.example.MyLangParser.WhileStmtContext ctx) {
        if (abortExecution) return null;

        while (true) {
            Object cond = visit(ctx.expr());
            if (!(cond instanceof Boolean)) {
                reportError("La condición del 'while' debe ser Booleana.");
                break;
            }
            if (!(Boolean) cond) break;

            visit(ctx.block());
            if (abortExecution) break;
        }
        return null;
    }

    @Override
    public Object visitForStmt(org.example.MyLangParser.ForStmtContext ctx) {
        // for (Int i=0; i<10; i=i+1) { }
        scopes.push(new HashMap<>()); // Scope para la variable i

        visit(ctx.varDecl()); // Init: Int i = 0;

        while(true) {
            if (abortExecution) break;

            // Condición: i < 10
            Object cond = visit(ctx.expr());
            if (!(cond instanceof Boolean) || !((Boolean) cond)) break;

            // Cuerpo
            visit(ctx.block());

            // Incremento/Update: i = i + 1
            visit(ctx.assign());
        }

        scopes.pop();
        return null;
    }

    /* ============================================================
       EXPRESIONES
    ============================================================ */

    @Override
    public Object visitInt(org.example.MyLangParser.IntContext ctx) {
        return Integer.parseInt(ctx.INT().getText());
    }

    @Override
    public Object visitDouble(org.example.MyLangParser.DoubleContext ctx) {
        return Double.parseDouble(ctx.DOUBLE().getText());
    }

    @Override
    public Object visitStr(org.example.MyLangParser.StrContext ctx) {
        String s = ctx.STRING().getText();
        return s.substring(1, s.length() - 1); // Quitar comillas
    }

    @Override
    public Object visitBoolTrue(org.example.MyLangParser.BoolTrueContext ctx) { return true; }

    @Override
    public Object visitBoolFalse(org.example.MyLangParser.BoolFalseContext ctx) { return false; }

    @Override
    public Object visitId(org.example.MyLangParser.IdContext ctx) {
        return lookupVariable(ctx.ID().getText());
    }

    @Override
    public Object visitParens(org.example.MyLangParser.ParensContext ctx) {
        return visit(ctx.expr());
    }

    // Negación (!) o Menos Unario (-)
    @Override
    public Object visitUnary(org.example.MyLangParser.UnaryContext ctx) {
        Object val = visit(ctx.expr());
        if (ctx.op.getText().equals("!")) {
            if (val instanceof Boolean) return !(Boolean)val;
            reportError("Operador '!' solo aplica a Boolean.");
        } else if (ctx.op.getText().equals("-")) {
            if (val instanceof Integer) return -(Integer)val;
            if (val instanceof Double) return -(Double)val;
            reportError("Operador '-' solo aplica a números.");
        }
        return null;
    }

    // *, /, %
    @Override
    public Object visitMulDiv(org.example.MyLangParser.MulDivContext ctx) {
        Object left = visit(ctx.expr(0));
        Object right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (left instanceof Number && right instanceof Number) {
            double l = ((Number) left).doubleValue();
            double r = ((Number) right).doubleValue();

            if (op.equals("*")) {
                if (left instanceof Integer && right instanceof Integer) return (int)l * (int)r;
                return l * r;
            }
            if (op.equals("/")) {
                if (r == 0) { reportError("División por cero."); return 0; }
                if (left instanceof Integer && right instanceof Integer) return (int)l / (int)r; // División entera
                return l / r;
            }
            if (op.equals("%")) {
                return (int)l % (int)r; // Módulo típicamente en enteros
            }
        }
        reportError("Operación inválida: " + left + " " + op + " " + right);
        return 0;
    }

    // +, -
    @Override
    public Object visitAddSub(org.example.MyLangParser.AddSubContext ctx) {
        Object left = visit(ctx.expr(0));
        Object right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (op.equals("+")) {
            if (left instanceof String || right instanceof String) return left.toString() + right.toString();
            if (left instanceof Double || right instanceof Double) return ((Number)left).doubleValue() + ((Number)right).doubleValue();
            if (left instanceof Integer && right instanceof Integer) return (Integer)left + (Integer)right;
        } else { // Menos
            if (left instanceof Number && right instanceof Number) {
                if (left instanceof Double || right instanceof Double) return ((Number)left).doubleValue() - ((Number)right).doubleValue();
                return (Integer)left - (Integer)right;
            }
        }
        reportError("Operación inválida en Add/Sub.");
        return 0;
    }

    // <, >, <=, >=
    @Override
    public Object visitRelational(org.example.MyLangParser.RelationalContext ctx) {
        Object left = visit(ctx.expr(0));
        Object right = visit(ctx.expr(1));

        if (left instanceof Comparable && right instanceof Comparable) {
            double l = ((Number) left).doubleValue();
            double r = ((Number) right).doubleValue();
            switch (ctx.op.getText()) {
                case "<": return l < r;
                case ">": return l > r;
                case "<=": return l <= r;
                case ">=": return l >= r;
            }
        }
        reportError("Comparación inválida.");
        return false;
    }

    // ==, !=
    @Override
    public Object visitEquality(org.example.MyLangParser.EqualityContext ctx) {
        Object left = visit(ctx.expr(0));
        Object right = visit(ctx.expr(1));

        if (ctx.op.getText().equals("==")) return Objects.equals(left, right);
        else return !Objects.equals(left, right);
    }

    // &&
    @Override
    public Object visitLogicAnd(org.example.MyLangParser.LogicAndContext ctx) {
        Object left = visit(ctx.expr(0));
        // Evaluación de corto circuito: si izquierda es false, retorna false sin evaluar derecha
        if (left instanceof Boolean && !((Boolean)left)) return false;

        Object right = visit(ctx.expr(1));
        if (left instanceof Boolean && right instanceof Boolean) {
            return (Boolean) left && (Boolean) right;
        }
        reportError("Operador '&&' requiere booleanos.");
        return false;
    }

    // ||
    @Override
    public Object visitLogicOr(org.example.MyLangParser.LogicOrContext ctx) {
        Object left = visit(ctx.expr(0));
        if (left instanceof Boolean && (Boolean)left) return true;

        Object right = visit(ctx.expr(1));
        if (left instanceof Boolean && right instanceof Boolean) {
            return (Boolean) left || (Boolean) right;
        }
        reportError("Operador '||' requiere booleanos.");
        return false;
    }
}