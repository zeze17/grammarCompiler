package org.example;

import org.antlr.v4.runtime.*;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception {

        // Tu código fuente
        String sourceCode = "startProgram RangoEdad\n" +
                "Int edad = 25;\n" +
                "Int min = 18;\n" +
                "Int max = 65;\n" +
                "\n" +
                "// Validar si edad >= 18 AND edad <= 65\n" +
                "if (edad >= min && edad <= max) {\n" +
                "  print(\"Edad valida\");\n" +
                "}\n" +
                "else {\n" +
                "  print(\"Edad no valida\");\n" +
                "}\n" +
                "endProgram\n";

        // 1. Compilación (Front-end)
        org.example.MyLangLexer lexer = new org.example.MyLangLexer(CharStreams.fromString(sourceCode));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        org.example.MyLangParser parser = new org.example.MyLangParser(tokens);
        org.example.MyLangParser.ProgramContext tree = parser.program();

        // 2. Generación de Código Intermedio (Middle-end)
        LlvmVisitor llvmVisitor = new LlvmVisitor();
        llvmVisitor.visit(tree);
        String llvmCode = llvmVisitor.getCode();

        // 3. Guardar el archivo .ll (Para el Back-end)
        try (FileWriter writer = new FileWriter("programa.ll")) {
            writer.write(llvmCode);
            System.out.println("✅ Archivo 'programa.ll' generado correctamente.");
            System.out.println("Ahora usa CLANG para compilarlo a código máquina.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}