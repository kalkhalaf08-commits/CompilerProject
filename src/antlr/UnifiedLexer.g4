lexer grammar UnifiedLexer;

// ======== HTML + Jinja ========

STYLE_OPEN
    : '<style>' -> pushMode(CSS_MODE)
    ;


SCRIPT_JSON_OPEN
    : '<script>' -> pushMode(JSON_MODE)
    ;


DOCTYPE     : '<!' 'DOCTYPE' (~[>])* '>' ;//كرّر أي محرف ليس علامة >، صفر مرة أو أكثر.(~[>])*
COMMENT     : '<!--' .*? '-->' -> skip ;//.*?  أي سلسلة من أي محارف، بطول صفر أو أكثر، مع الأخذ في الاعتبار أقصر تطابق ممكن حتى نصل إلى التعبير التالي (وهو -->).

OPEN        : '<' -> pushMode(TAG);
TEXT        : (~[<{}\r\n])+ ;
NEWLINE     : [\r\n]+ ;
CR          : '\r' -> skip ;//تعني "ارجع إلى بداية السطر" ($\backslash r$) ثم "انزل إلى السطر التالي" ($\backslash n$)
WS          : [ \t]+ -> skip ;

JINJA_EXPR        : '{{' .*? '}}' ;//يطابق {{ variable }}
JINJA_STMT_IF     : '{%' WS* 'if' .*? '%}' ;//{% if condition %}
JINJA_STMT_ELSE   : '{%' WS* 'else' WS* '%}' ;
JINJA_STMT_ENDIF  : '{%' WS* 'endif' WS* '%}' ;
JINJA_STMT_FOR    : '{%' WS* 'for' .*? '%}' ;
JINJA_STMT_ENDFOR : '{%' WS* 'endfor' WS* '%}' ;
JINJA_STMT_BLOCK  : '{%' WS* 'block' .*? '%}' ;
JINJA_STMT_ENDBLOCK : '{%' WS* 'endblock' WS* '%}' ;
JINJA_STMT_EXTENDS : '{%' WS* 'extends' .*? '%}' ;
JINJA_STMT        : '{%' .*? '%}' ;//أي تعليمة Jinja عامة

mode TAG;
CLOSE       : '>' -> popMode ;
SLASH       : '/' ;
EQUALS      : '=' ;
ATTR_VALUE  : '"' ( ~["\\] | '\\' . )* '"' ;//   '\\' . هي معناها اقبل \ يتبعها أي محرف واحد (بما في ذلك " أو \).
                                            //    ~["\\]  و هي معناها أي محرف ما عدا علامة الاقتباس المزدوجة (") والشرطة المائلة العكسية (\)
NAME        : [a-zA-Z_:][a-zA-Z0-9_:.\\-]* ;//يجب أن يبدأ الاسم بحرف، أو شرطة سفلية، أو نقطتين رأسيتين
                                            //بعد المحرف الأول، يُسمح بأي من الحروف الأبجدية، الأرقام، الشرطة السفلية، النقطتين الرأسيتين، النقطة، الشرطة الواصلة، أو الشرطة المائلة العكسية.
WS_TAG      : [ \t\r\n]+ -> skip ;

mode CSS_MODE;

// Keywords FIRST
FONT_FAMILY      : 'font-family';
DIRECTION        : 'direction';
BACKGROUND_COLOR : 'background-color';
PADDING          : 'padding';
MAX_WIDTH        : 'max-width';
MARGIN           : 'margin';
BACKGROUND       : 'background';
BORDER_RADIUS    : 'border-radius';
BOX_SHADOW       : 'box-shadow';
TEXT_ALIGN       : 'text-align';
COLOR            : 'color';
DISPLAY          : 'display';
MARGIN_TOP       : 'margin-top';
WIDTH            : 'width';
BORDER           : 'border';
CURSOR           : 'cursor';
LIST_STYLE       : 'list-style';
TEXT_DECORATION  : 'text-decoration';
MARGIN_BOTTOM    : 'margin-bottom';

// Important: CLASS_SELECTOR must appear BEFORE DOT and IDENTIFIER
CLASS_SELECTOR : '.' IDENTIFIER ;//يطابق .container

LBRACE      : '{' ;
RBRACE      : '}' ;
COLON       : ':' ;
SEMICOLON   : ';' ;
DOT         : '.' ;
HASH        : '#' ;

FUNCTION    : IDENTIFIER '(' (~[)])+ ')' ;// مثل rgb(255,0,0)  كرّر أي محرف ليس قوس إغلاق )، مرة واحدة على الأقل.
IDENTIFIER  : [a-zA-Z][a-zA-Z0-9_-]* ;
VALUE       : [0-9#,%()\-][a-zA-Z0-9#,%()\-]* ;
WS_CSS      : [ \t\r\n]+ -> skip ;




STYLE_CLOSE
    : '</style>' -> popMode
    ;


mode JSON_MODE;

LBRACE_JSON  : '{' ;
RBRACE_JSON  : '}' ;
LBRACKET     : '[' ;
RBRACKET     : ']' ;
COLON_JSON   : ':' ;
COMMA        : ',' ;

TRUE         : 'true' ;
FALSE        : 'false' ;
NULL         : 'null' ;

STRING       : '"' ( ESC | ~["\\] )* '"' ;
NUMBER       : '-'? INT ('.' [0-9]+)? EXP? ;//  ? تعني أن هذا الجزء اختياري

fragment INT : '0' | [1-9] [0-9]* ;//العدد الصحيح هو إما الرقم 0، أو أي عدد آخر يبدأ برقم من 1 إلى 9 (ممنوع الصفر البادئ)، يتبعه أي عدد من الأرقام.
fragment EXP : [eE] [+\-]? [0-9]+ ;//إشارة الأُسّ: [+\-]?
fragment ESC : '\\' (["\\/bfnrt] | 'u' HEX HEX HEX HEX) ;//تضمن هذه القاعدة أن أي تسلسل يتبعه المحلل يبدأ بـ \ يُعالج كرمز هروب، ويجب أن يتبع إما أحد محارف الهروب القياسية المحددة، أو تسلسل ترميز يونيكود المكون من u وأربعة أرقام سداسية عشرية.
fragment HEX : [0-9a-fA-F] ;

WS_JSON      : [ \t\r\n]+ -> skip ;

SCRIPT_JSON_CLOSE
    : '</script>' -> popMode
    ;

//fragment       لمعنى: كما شرحنا سابقاً، هذا يعني أن EXP ليس رمزًا نهائيًا بحد ذاته، بل هو وحدة بناء مساعدة تُستخدم داخل تعريف رمز أكبر (مثل قاعدة NUMBER).