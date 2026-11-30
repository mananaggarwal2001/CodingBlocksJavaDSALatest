package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q20_Is_ArmsStrong_Number {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(isArmstrongNumberFinal(number));
    }

    private static boolean isArmstrongNumberFinal(int number) {
        int tempNumber = number;
        int countDigits = countDigitsFinal(number);
        int sum = 0;
        while (tempNumber != 0) {
            int remainder = tempNumber % 10;
            sum += (int) Math.pow(remainder, countDigits);
            tempNumber /= 10;
        }
        return number == sum;
    }

    private static int countDigitsFinal(int number) {
        int count = 0;
        while (number != 0) {
            count++;
            number /= 10;
        }
        return count;
    }
}
