grammar BasicJava;

template : (expr | ifStatement | forStatement | text)* ;

expr
    : MODEL_KW DOT ID  #ModelProperty
    | MODEL_KW         #ModelBase
    ;

ifStatement
    : IF_KW LPAREN expr RPAREN LBRACE template RBRACE
    ;

forStatement
    : FOR_KW LPAREN ID IN_KW expr RPAREN LBRACE template RBRACE
    ;

text
    : (ID | WS | OTHER | DOT | LPAREN | RPAREN | LBRACE | RBRACE)+
    ;

MODEL_KW : '@model' ;
IF_KW    : '@if' ;
FOR_KW   : '@for' ;
IN_KW    : 'in' ;

LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
DOT    : '.' ;

ID    : [a-zA-Z_][a-zA-Z0-9_]* ;
WS    : [ \t\r\n]+ ;
OTHER : . ;