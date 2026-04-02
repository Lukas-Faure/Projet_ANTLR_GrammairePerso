grammar ArrayOperations;
/** more complex grammar on vector operations *
//**
* added : variable declaration, affectations, ouptut of variables
* need for semantic verifications
*
- no redeclaration of variable *
- use of undeclared variable
*
- affectation to non conformant type
*/
/* GRAMMAR RULES, annotated; lowercase letters */

program : instruction+ EOF ;

instruction : simpleop #simpleopinstruction
            | vardecl #vardeclinstruction
            | affectation #affectationinstruction
            | varout #varoutinstruction
            | readarray #readarrayinstruction
            | ifStatement #ifinstruction
            ;

simpleop : SUM vector ';' #sum
    | PROD vector ';' #prod
    | MAX vector ';'  #max
    | MIN vector ';' #min
    | SORT vector ';' #sort
    | SECONDMIN vector ';' #secondmin
    | SECONDMAX vector ';' #secondmax
    | MEDIAN vector ';' #median
    | MEAN vector ';' #mean
    | ISEMPTY vector ';' #isempty
    ;

vardecl : ARRAY_TYPE ID ';'                 #vararray
        | ARRAY_TYPE ID '=' array ';'       #initvararray
        | INT_TYPE ID ';'                   #varint
        | INT_TYPE ID '=' INT ';'           #initvarint
        | REAL_TYPE ID ';'                  #varreal
        | REAL_TYPE ID '=' FLOAT ';'        #initvarreal
        | BOOLEAN_TYPE ID ';'               #varboolean
        | BOOLEAN_TYPE ID '=' BOOLEAN ';'   #initvarboolean
        ;

affectation : ID '=' simpleop               #affectsimpleop
            | ID '=' doubleop               #affectdoubleop
            | ID '=' intarrayop             #affectintarrayop
            | ID '=' array ';'              #affectarray
            | ID '=' INT ';'                #affectint
            | ID '=' FLOAT ';'              #affectfloat
            | ID '=' BOOLEAN ';'            #affectboolean
            | ID '=' mapop                  #affectmapop
            | ID '=' anoninput ';'          #affectanoninput
            ;

doubleop : UNION vector vector ';'        #union
         | INTERSECTION vector vector ';' #intersection
         | DIFFERENCE vector vector ';'   #difference
         ;

varout : ID ';'
;

vector : array
       | ID
       | ID '[' INT '..' INT ']'
       ;

array : '[' INT (',' INT)* ']';

intarrayop : NBVALSUP scalar vector ';' #nbvalsup ;

scalar : INT | ID ;

mapop : MAP operation scalar vector ';' #mapOperation ;

operation : ADD | SUB | MUL | DIV ;

readarray : READARRAY scalar ID ';' ;

anoninput : READARRAY scalar #readAnonArrayOp
          | READINT          #readAnonIntOp
          ;

ifStatement : IF '(' condition ')' block (ELSE block)? ;

condition : ID
          | simpleop
          ;

block : '{' instruction* '}' ;
/** LEXER RULES, they use UPPERCASE letters */
// tokens are matched in the order they are declared
INT : '0' | [1-9][0-9]* ; // Define token INT as 0 or [1-9] followed by digits
// KEYWORDS, before other "words" because of the top-down match
// we want to recognize them first, if not a keyword then something else
SUM : 'sum';
PROD : 'prod';
MAX : 'max';
MIN : 'min';
SORT : 'sort';
SECONDMIN : 'secondmin';
SECONDMAX : 'secondmax';
MEDIAN : 'median';
ARRAY_TYPE : 'array';
INT_TYPE : 'int';

UNION : 'union';
INTERSECTION : 'intersection';
DIFFERENCE : 'difference';
NBVALSUP : 'nbvalsup';

MEAN : 'mean';
REAL_TYPE : 'real';
FLOAT : [0-9]+ '.' [0-9]+ ;

ISEMPTY : 'isempty';
BOOLEAN_TYPE : 'boolean';
BOOLEAN : 'true' | 'false';

MAP : 'map';
ADD : 'add';
SUB : 'sub';
MUL : 'mul';
DIV : 'div';

READARRAY : 'readarray';

READINT : 'readint';

IF : 'if';
ELSE : 'else';
// IDENTIFIERS, after the keywords
ID : [a-z][a-zA-Z0-9_]*;
WS : [ \t\r\n]+ -> skip ; // Define whitespace rule, toss it out