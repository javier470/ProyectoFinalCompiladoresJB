grammar IndustrialDSLJB;

@header {
package generated;
}

programa
    : sentencia+ EOF
    ;

sentencia
    : maquina
    | alarma
    | asignacion
    | condicion
    ;

maquina
    : 'maquina' ID accion ';'
    ;

accion
    : 'iniciar'
    | 'detener'
    ;

alarma
    : 'alarma' estado ';'
    ;

estado
    : 'encender'
    | 'apagar'
    ;

asignacion
    : ID '=' valor ';'
    ;

valor
    : NUMBER
    | STRING
    ;

condicion
    : 'si' expresion 'entonces'
      sentencia+
      'fin'
    ;

expresion
    : ID operador NUMBER
    ;

operador
    : '>'
    | '<'
    | '>='
    | '<='
    | '=='
    | '!='
    ;


ID
    : [a-zA-Z_][a-zA-Z0-9_]*
    ;

NUMBER
    : [0-9]+
    ;

STRING
    : '"' .*? '"'
    ;

WS
    : [ \t\r\n]+ -> skip
    ;