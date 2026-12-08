package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q8_Playing_With_Good_Strings {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        lengthOfLargestString(inputString);
    }

    private static void lengthOfLargestString(String inputString) {
        int count = 0;
        int finalAnswer = Integer.MIN_VALUE;
        for (int i = 0; i < inputString.length(); i++) {
            if (inputString.charAt(i) == 'a' || inputString.charAt(i) == 'e' || inputString.charAt(i) == 'i' || inputString.charAt(i) == 'o' || inputString.charAt(i) == 'u') {
                count++;
                finalAnswer = Math.max(count, finalAnswer);
            } else {
                finalAnswer = Math.max(finalAnswer, count);
                count = 0;
            }
        }
        System.out.println(finalAnswer);
    }
}
