lexer grammar JsonLexer;

// الرموز الخاصة
LBRACE  : '{';
RBRACE  : '}';
LBRACKET: '[';
RBRACKET: ']';
COLON   : ':';
COMMA   : ',';

// أنواع البيانات
TRUE    : 'true';
FALSE   : 'false';
NULL    : 'null';

// السلاسل النصية
STRING
    : '"' ( ESC | ~["\\] )* '"'
    ;

// الأرقام
NUMBER
    : '-'? INT ('.' [0-9]+)? EXP?
    ;

fragment INT : '0' | [1-9] [0-9]* ;
fragment EXP : [eE] [+\-]? [0-9]+ ;

// الهروب داخل النص
fragment ESC
    : '\\' (["\\/bfnrt] | 'u' HEX HEX HEX HEX)
    ;

fragment HEX : [0-9a-fA-F];

// تجاهل المسافات
WS : [ \t\r\n]+ -> skip;
