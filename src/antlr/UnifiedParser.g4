parser grammar UnifiedParser;

options { tokenVocab = UnifiedLexer; }

// Root entry
program
    : (htmlDocument
      | styleBlock
      | scriptJsonBlock
      | cssStylesheet
      | jsonDocument
      )+ EOF
    ;

// ======== HTML + Jinja ========

htmlDocument
    : (doctype
      | element
      | misc
      | NEWLINE
      )+
    ;

doctype
    : DOCTYPE
    ;

styleBlock
    : STYLE_OPEN cssStylesheet? STYLE_CLOSE*
    ;

scriptJsonBlock
    : SCRIPT_JSON_OPEN jsonDocument? SCRIPT_JSON_CLOSE
    ;

misc
    : TEXT
    | JINJA_EXPR
    | jinjaStmt
    ;

element
    : startTag content endTag                #normalElement
    | selfClosingTag                          #selfClosingElement
    | emptyTag                                #emptyTagElement
    ;

startTag
    : OPEN NAME attribute* CLOSE
    ;

endTag
    : OPEN SLASH NAME CLOSE
    ;

selfClosingTag
    : OPEN NAME attribute* SLASH CLOSE
    ;

emptyTag
    : OPEN NAME attribute* CLOSE
    ;

content
    : (element | misc | NEWLINE)*
    ;

attribute
    : NAME EQUALS ATTR_VALUE
    | NAME
    ;

// ======== Jinja statements ========

jinjaStmt
    : jinjaIf
    | jinjaFor
    | jinjaBlock
    | jinjaExtends
    | JINJA_STMT
    ;

jinjaIf
    : JINJA_STMT_IF content JINJA_STMT_ENDIF
    ;

jinjaFor
    : JINJA_STMT_FOR content (JINJA_STMT_ELSE content)? JINJA_STMT_ENDFOR
    ;

jinjaBlock
    : JINJA_STMT_BLOCK content JINJA_STMT_ENDBLOCK
    ;

jinjaExtends
    : JINJA_STMT_EXTENDS
    ;

// ======== CSS ========

cssStylesheet
    : ruleSet+
    ;

ruleSet
    : selector LBRACE declaration* RBRACE
    ;

selector
    : simpleSelector ( simpleSelector )*
    ;

simpleSelector
    : elementSelector ( pseudoClass )?
    ;

elementSelector
    : IDENTIFIER
    | CLASS_SELECTOR
    ;

pseudoClass
    : COLON IDENTIFIER
    ;

declaration
    : property COLON valueGroup SEMICOLON
    ;

valueGroup
    : (VALUE | IDENTIFIER | HASH | DOT | COLON | CLASS_SELECTOR | NUMBER | STRING | FUNCTION)+
    ;

property
    : FONT_FAMILY
    | DIRECTION
    | BACKGROUND_COLOR
    | PADDING
    | MAX_WIDTH
    | MARGIN
    | BACKGROUND
    | BORDER_RADIUS
    | BOX_SHADOW
    | TEXT_ALIGN
    | COLOR
    | DISPLAY
    | MARGIN_TOP
    | WIDTH
    | BORDER
    | CURSOR
    | LIST_STYLE
    | TEXT_DECORATION
    | MARGIN_BOTTOM
    ;

// ======== JSON ========

jsonDocument
    : object
    |array
    ;


// Value definition
value:
  array                             #ArrayValue
     |DOUBLE                            #Double
     | INT                               #Integer
     | STRING                            #String
     | object                            #ObjectValue

     | TRUE                              #Bool
     | FALSE                             #Bool
     | NULL                              #Null
     ;

object
    : LBRACE_JSON (pair (COMMA pair)*)? RBRACE_JSON
    | LBRACE_JSON RBRACE_JSON
    ;

// Objecvt definition
//object : LKB (keyValue (CM keyValue)*)? RKB
//       ;





pair
    : STRING COLON_JSON value
    ;

array
    : LBRACKET (value (COMMA value)*)? RBRACKET
    | LBRACKET RBRACKET
    ;

    // Array definition
    //array : LSB (value (CM value)*)? RSB
      //    ;