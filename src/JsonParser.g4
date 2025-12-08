parser grammar JsonParser;

options { tokenVocab = JSONLexer; }

// نقطة البداية
json
    : value
    ;

// القيم الممكنة في JSON
value
    : object
    | array
    | STRING
    | NUMBER
    | TRUE
    | FALSE
    | NULL
    ;

// تعريف كائن JSON
object
    : LBRACE pair (COMMA pair)* RBRACE
    | LBRACE RBRACE
    ;

// key : value
pair
    : STRING COLON value
    ;

// المصفوفة
array
    : LBRACKET value (COMMA value)* RBRACKET
    | LBRACKET RBRACKET
    ;
