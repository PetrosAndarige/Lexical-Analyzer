public class lexAnalyzer {

    //Variables
    static int charClass;
    static String lexeme;
    static String nextChar;
    static int lexLen;
    static int token;
    static int nextToken;
    static int inputIndex = -1;
    static String data;

    //Character Classes
    final static int LETTER = 0;
    final static int DIGIT = 1;
    final static int UNKNOWN = 99;

    //Token Codes
    static int INT_LIT = 10;
    static int IDENT = 11;
    static int ASSIGN_OP = 20;
    static int ADD_OP = 21;
    static int SUB_OP = 22;
    static int MULT_OP = 23;
    static int DIV_OP = 24;
    static int LEFT_PAREN = 25;
    static int RIGHT_PAREN = 26;
    final static int FOR_CODE = 30;
    final static int IF_CODE = 31;
    final static int ELSE_CODE = 32;
    final static int WHILE_CODE = 33;
    final static int DO_CODE = 34;
    final static int INT_CODE = 35;
    final static int FLOAT_CODE = 36;
    final static int SWITCH_CODE = 37;
    final static int EOF = -1;



    static void getChar() {
        inputIndex = inputIndex + 1;
        if (inputIndex + 1 > data.length()) {
            nextChar = "EOF";
            charClass = EOF;
        } else {
            nextChar = String.valueOf(data.charAt(inputIndex));
            if (Character.isLetter(nextChar.charAt(0))) {
                charClass = LETTER;
            } else if (Character.isDigit(nextChar.charAt(0))) {
                charClass = DIGIT;
            } else {
                charClass = UNKNOWN;
            }
        }


    }

    static void getNonBlank() {
        
        while (nextChar == null || Character.isWhitespace(nextChar.charAt(0))) {
            getChar();
        }

    }

    static void addChar() {
        lexeme = lexeme + nextChar;
    }

    static void lookup(String lookupTerm) {
        switch (lookupTerm) {
            case "(":
                addChar();
                nextToken = LEFT_PAREN;
                break;
            case ")":
                addChar();
                nextToken = RIGHT_PAREN;
                break;
            case "+":
                addChar();
                nextToken = ADD_OP;
                break;
            case "-":
                addChar();
                nextToken = SUB_OP;
                break;
            case "*":
                addChar();
                nextToken = MULT_OP;
                break;
            case "/":
                addChar();
                nextToken = DIV_OP;
                break;
            case "=":
                addChar();
                nextToken = ASSIGN_OP;
                break;
            default:
                addChar();
                nextToken = EOF;
        }
    }

    static void lex() {
        lexeme = "";
        getNonBlank();
        switch (charClass) {
            case LETTER:
                addChar();
                getChar();
                while ((charClass == LETTER) || (charClass == DIGIT)) {
                    addChar();
                    getChar();
                }
                switch (lexeme) {
                    case "for":
                        nextToken = FOR_CODE;
                        break;
                    case "if":
                        nextToken = IF_CODE;
                        break;
                    case "else":
                        nextToken = ELSE_CODE;
                        break;
                    case "while":
                        nextToken = WHILE_CODE;
                        break;
                    case "do":
                        nextToken = DO_CODE;
                        break;
                    case "int":
                        nextToken = INT_CODE;
                        break;
                    case "float":
                        nextToken = FLOAT_CODE;
                        break;
                    case "switch":
                        nextToken = SWITCH_CODE;
                        break;
                    default:
                        nextToken = IDENT;
                        break;
                }
                break;
            case DIGIT:
                addChar();
                getChar();
                while (charClass == DIGIT) {
                    addChar();
                    getChar();
                }
                nextToken = INT_LIT;
                break;
            case UNKNOWN:
                lookup(nextChar);
                getChar();
                break;
            case EOF:
                nextToken = EOF;
                lexeme = lexeme + "EOF";
        }

        System.out.println("Next Token is " + nextToken + ", Next lexeme is " + lexeme);
        

    }
}