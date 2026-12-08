package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q7_Strings_Difference_In_Ascii_Codes {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        modifyString(inputString);
    }

    private static void modifyString(String inputString) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            if (i == 0) {
                builder.append(inputString.charAt(i));
            } else {
                builder.append(inputString.charAt(i) - inputString.charAt(i - 1)).append(inputString.charAt(i));
            }
        }
        System.out.println(builder);
    }
}
