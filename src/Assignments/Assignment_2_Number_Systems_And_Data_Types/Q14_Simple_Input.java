package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q14_Simple_Input {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while (true) {
            int inputNumber = sc.nextInt();
            sum += inputNumber;
            if (sum >= 0) {
                System.out.println(inputNumber);
            } else {
                break;
            }
        }
    }
}
