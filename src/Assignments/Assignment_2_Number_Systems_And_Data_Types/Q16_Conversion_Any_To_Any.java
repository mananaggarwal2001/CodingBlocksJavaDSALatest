package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q16_Conversion_Any_To_Any {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int sb = sc.nextInt(); // source base number;
        int db = sc.nextInt(); // destination base number
        int inputNumber = sc.nextInt(); // input number
        int firstNumberOutput = changeNumberBase(sb, 10, inputNumber);
        int finalNumberOutput = changeNumberBase(10, db, firstNumberOutput);
        System.out.println(finalNumberOutput);
    }

    private static int changeNumberBase(int sb, int db, int inputNumber) {
        int position = 0;
        int finalsum = 0;
        while (inputNumber != 0) {
            int remainder = inputNumber % db;
            finalsum += (int) (Math.pow(sb, position) * remainder);
            inputNumber /= db;
            position++;
        }
        return finalsum;
    }
}
