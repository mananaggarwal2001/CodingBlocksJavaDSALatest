package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q6_String_String_Compression {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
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
                builder.append(ch);
                if (count > 1) {
                    builder.append(count);
                }
                count = 1;
                ch = inputString.charAt(i);
            }
        }
        builder.append(ch);
        if (count > 1) {
            builder.append(count);
        }
        System.out.println(builder);
    }
}
