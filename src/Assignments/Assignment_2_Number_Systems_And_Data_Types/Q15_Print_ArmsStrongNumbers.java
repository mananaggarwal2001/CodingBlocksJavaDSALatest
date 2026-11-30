package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q15_Print_ArmsStrongNumbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int inputNumber1 = sc.nextInt();
        int inputNumber2 = sc.nextInt();
        printArmstrongNumber(inputNumber1, inputNumber2);
    }

    private static void printArmstrongNumber(int inputNumber1, int inputNumber2) {
        for (int i = inputNumber1; i <= inputNumber2; i++) {
            int numberOfDigits = findNumberOfDigits(i);
            boolean isArmstrongNumber = isArmstrongNumber1(numberOfDigits, i);
            if(isArmstrongNumber1(numberOfDigits, i)){
                System.out.println(i);
            }
        }
    }

    private static boolean isArmstrongNumber1(int numberOfDigits, int number) {
        int numberCheck = number;
        int sum = 0;
        while (number != 0) {
            int remainder = number % 10;
            sum += (int) Math.pow(remainder, numberOfDigits);
            number /= 10;
        }
        return numberCheck == sum;
    }

    private static int findNumberOfDigits(int number) {
        int count = 0;
        while (number != 0) {
            count++;
            number /= 10;
        }
        return count;
    }
}
