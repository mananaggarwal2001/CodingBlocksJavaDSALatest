package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q10_Strings_Remove_Duplicates {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        removeDuplicates(inputString);
    }

    private static void removeDuplicates(String inputString) {
        StringBuilder builder = new StringBuilder();
        builder.append(inputString.charAt(0));
        char ch = inputString.charAt(0);
        for (int i = 1; i < inputString.length(); i++) {
            if (ch == inputString.charAt(i)) {
                continue;
            }
            ch = inputString.charAt(i);
            builder.append(ch);
        }
        System.out.println(builder);
    }
}
