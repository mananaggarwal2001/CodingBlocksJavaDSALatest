package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q4_String_Toggle_Case {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        toggleCase(inputString);
    }

    private static void toggleCase(String inputString) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            char ch = inputString.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                String cString = String.valueOf(ch);
                cString = cString.toLowerCase();
                result.append(cString);
            } else {
                String cString = String.valueOf(ch);
                cString = cString.toUpperCase();
                result.append(cString);
            }
        }
        System.out.println(result);
    }
}