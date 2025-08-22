

import java.io.File;

import java.io.FileNotFoundException;

import java.util.Scanner;

public class parsingAssignmentMain {


    public static void main(String[] args) {
        try {
            File myObj = new File("/Users/petrosandarige/Library/Mobile Documents/com~apple~TextEdit/Documents/inputFile.txt");
            Scanner myReader = new Scanner(myObj);

            lexAnalyzer.data = myReader.nextLine();
            System.out.println(lexAnalyzer.data);

            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        

        lexAnalyzer.lex();

        recursiveDescentParser.expr();

    }
}