package Assignments.Assignment_5_Strings;

import java.util.Arrays;
import java.util.Scanner;

public class Q9_Form_Biggest_Number {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int size = sc.nextInt();
            String[] numberArray = new String[size];
            for (int i = 0; i < numberArray.length; i++) {
                numberArray[i] = sc.next();
            }
            // this part is the main part for solving this question.
            Arrays.sort(numberArray, (a, b) -> (b + a).compareTo(a + b));
            StringBuilder builder = new StringBuilder();
            for (String input : numberArray) {
                builder.append(input);
            }
            System.out.println(builder);
        }
    }
}
