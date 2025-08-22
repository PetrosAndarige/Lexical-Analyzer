public class recursiveDescentParser {

    static void expr() {
        System.out.println("Enter <expr>");

        term();

        while ((lexAnalyzer.nextToken == lexAnalyzer.SUB_OP) || (lexAnalyzer.nextToken == lexAnalyzer.ADD_OP)) {
            lexAnalyzer.lex();
            term();
        }

        System.out.println("Exit <expr>");

    }

    static void term() {
        System.out.println("Enter <term>");

        factor();

        while ((lexAnalyzer.nextToken == lexAnalyzer.MULT_OP) || (lexAnalyzer.nextToken == lexAnalyzer.DIV_OP)) {
            lexAnalyzer.lex();
            factor();
        }

        System.out.println("Enter <term>");
    }


    static void factor() {
        System.out.println("Enter <factor>");

        if ((lexAnalyzer.nextToken == lexAnalyzer.IDENT) || (lexAnalyzer.nextToken == lexAnalyzer.INT_LIT)) {
            lexAnalyzer.lex();

        } else {
            if (lexAnalyzer.nextToken == lexAnalyzer.LEFT_PAREN) {
                lexAnalyzer.lex();
                expr();
                if (lexAnalyzer.nextToken == lexAnalyzer.RIGHT_PAREN) {
                    lexAnalyzer.lex();
                } else {
                   System.out.println("ERROR");
                }
            } else {
                System.out.println("ERROR");
            }
        }

        System.out.println("Exit <factor>");
    }

}
