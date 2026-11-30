package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q19_Odd_And_Even_Back_In_Delhi {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            long inputNumber = sc.nextInt();
            printWhetherDriveOrNot(inputNumber);
        }
    }

    private static void printWhetherDriveOrNot(long inputNumber) {
        int oddDigitsSum = 0;
        int evenDigitsSum = 0;
        while (inputNumber != 0) {
            long remainder = inputNumber % 10;
            if (remainder % 2 == 0) {
                evenDigitsSum += remainder;
            } else {
                oddDigitsSum += remainder;
            }
            inputNumber /= 10;
        }
        if (evenDigitsSum % 4 == 0 || oddDigitsSum % 3 == 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
