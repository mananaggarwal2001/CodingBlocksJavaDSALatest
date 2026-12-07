package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q1_Can_You_Read_This {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();
        inputString = inputString.trim();
        findWordsInString(inputString);
    }

    private static void findWordsInString(String inputString) {
        String[] arrayString= inputString.split("(?=[A-Z])");
        for(String word: arrayString){
            System.out.println(word);
        }
    }
}