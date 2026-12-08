package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q3_String_Compression {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();
        stringCompression(inputString);
    }

    private static void stringCompression(String inputString) {
        StringBuilder builder = new StringBuilder();
        char ch = inputString.charAt(0);
        int count = 1;
        for (int i = 1; i < inputString.length(); i++) {
            if (ch == inputString.charAt(i)) {
                count++;
            } else {
                builder.append(ch).append(count);
                count = 1;
                ch = inputString.charAt(i);
            }
        }
        builder.append(ch).append(count);
        System.out.println(builder);
    }
}