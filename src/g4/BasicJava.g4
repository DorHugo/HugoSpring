grammar BasicJava;

template : (expr | ifStatement | forStatement | text)* ;

expr
    : MODEL_KW DOT ID  #ModelProperty
    | MODEL_KW         #ModelBase
    ;

ifStatement
    : IF_KW WS? LPAREN WS? expr WS? RPAREN WS? LBRACE template RBRACE (WS? ELSE_KW WS? LBRACE template RBRACE)?
    ;

forStatement
    : FOR_KW WS? LPAREN WS? ID WS+ IN_KW WS+ expr WS? RPAREN WS? LBRACE template RBRACE
    ;

text
    : (ID | WS | OTHER | DOT | LPAREN | RPAREN | LBRACE | RBRACE)+
    ;

MODEL_KW : '@model' ;
IF_KW    : '@if' ;
FOR_KW   : '@for' ;
IN_KW    : 'in' ;
ELSE_KW : '@else' ;

LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
DOT    : '.' ;

ID    : [a-zA-Z_][a-zA-Z0-9_]* ;
WS    : [ \t\r\n]+ ;
OTHER : . ;