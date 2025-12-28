grammar HugoSpringTemplate;

template : (expr | ifStatement | forStatement | text)* ;

expr
    : (MODEL | VAR_REF) DOT ID  #ModelProperty
    | (MODEL | VAR_REF)         #ModelBase
    ;

ifStatement
    : IF WS? LPAREN WS? expr WS? RPAREN WS? LBRACE template RBRACE (WS? ELSE WS? LBRACE template RBRACE)?
    ;

forStatement
    : FOR WS? LPAREN WS? ID WS+ IN WS+ expr WS? RPAREN WS? LBRACE template RBRACE
    ;

text
    : (ID | WS | OTHER | DOT | LPAREN | RPAREN | LBRACE | RBRACE)+
    ;

MODEL : '@model' ;
IF    : '@if' ;
FOR   : '@for' ;
IN    : 'in' ;
ELSE : '@else' ;

VAR_REF : '@' [a-zA-Z_][a-zA-Z0-9_]* ;

LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
DOT    : '.' ;

ID    : [a-zA-Z_][a-zA-Z0-9_]* ;
WS    : [ \t\r\n]+ ;
OTHER : . ;