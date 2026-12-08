package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q5_String_Odd_Even_Character {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        changeString(inputString);
    }

    private static void changeString(String inputString) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            char ch = inputString.charAt(i);
            if (i % 2 == 0) {
                builder.append((char)(ch + 1));
            } else {
                builder.append((char)(ch - 1));
            }
        }
        System.out.println(builder);
    }
}
