grammar MyLang;

@header {
package org.example;
}

/* ============================================================
   PARSER RULES
   ============================================================ */

program
    : START ID? statements END
    ;

statements
    : (statement)*
    ;

statement
    : varDecl
    | assign
    | printStmt
    | forStmt
    | whileStmt
    | ifStmt
    | block
    | SEMI
    ;

varDecl
    : type ID ASSIGN expr SEMI
    ;

type
    : INT_TYPE
    | STRING_TYPE
    | BOOL_TYPE
    | DOUBLE_TYPE
    ;

assign
    : ID ASSIGN expr SEMI
    ;

printStmt
    : PRINT LPAREN expr RPAREN SEMI
    ;

forStmt
    : FOR LPAREN varDecl expr SEMI assign RPAREN block
    ;

whileStmt
    : WHILE LPAREN expr RPAREN block
    ;

ifStmt
    : IF LPAREN expr RPAREN block (ELSE block)?
    ;

block
    : LBRACE statements RBRACE
    ;

/* ============================================================
   EXPRESSIONS
   ============================================================ */
expr
    : LPAREN expr RPAREN                # Parens
    | op=('!'|'-') expr          # Unary
    | expr op=('*'|'/'|'%') expr        # MulDiv
    | expr op=('+'|'-') expr            # AddSub
    | expr op=('<'|'>'|'<='|'>=') expr  # Relational
    | expr op=('=='|'!=') expr          # Equality
    | expr op='&&' expr                 # LogicAnd
    | expr op='||' expr                 # LogicOr
    | INT                               # Int
    | DOUBLE                            # Double
    | STRING                            # Str
    | TRUE                              # BoolTrue
    | FALSE                             # BoolFalse
    | ID                                # Id
    ;

/* ============================================================
   LEXER RULES
   ============================================================ */

START      : 'startProgram';
END        : 'endProgram';
PRINT      : 'print';
FOR        : 'for';
WHILE      : 'while';
IF         : 'if';
ELSE       : 'else';

INT_TYPE   : 'Int';
STRING_TYPE: 'String';
BOOL_TYPE  : 'Boolean';
DOUBLE_TYPE: 'Double';
TRUE       : 'true';
FALSE      : 'false';

SEMI       : ';';
ASSIGN     : '=';
LPAREN     : '(';
RPAREN     : ')';
LBRACE     : '{';
RBRACE     : '}';

PLUS       : '+';
MINUS      : '-';
MULT       : '*';
DIV        : '/';
MOD        : '%';
NOT        : '!';

EQ         : '==';
NEQ        : '!=';
LTE        : '<=';
GTE        : '>=';
LT         : '<';
GT         : '>';
AND        : '&&';
OR         : '||';

INT        : [0-9]+;
DOUBLE     : [0-9]+ '.' [0-9]+;
STRING     : '"' (~["\\] | '\\' .)* '"';
ID         : [A-Za-z][A-Za-z0-9_]*;

WS           : [ \t\r\n]+ -> skip;
LINE_COMMENT : '//' ~[\r\n]* -> skip;