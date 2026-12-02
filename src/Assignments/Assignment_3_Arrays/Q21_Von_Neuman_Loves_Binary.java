package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q21_Von_Neuman_Loves_Binary {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            String numberString = sc.next();
            System.out.println(binaryToDecimal(numberString));
        }
    }

    private static int binaryToDecimal(String numberString) {
        int powerCounter = 0;
        int finalAns = 0;
        for (int i = numberString.length() - 1; i > -1; i--) {
            int integer = numberString.charAt(i) - '0';
            if (integer == 1) {
                finalAns += (int) Math.pow(2, powerCounter);
            }
            powerCounter++;
        }
        return finalAns;
    }
}
