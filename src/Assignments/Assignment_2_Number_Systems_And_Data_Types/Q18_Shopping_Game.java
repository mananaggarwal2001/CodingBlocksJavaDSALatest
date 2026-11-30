package Assignments.Assignment_2_Number_Systems_And_Data_Types;

import java.util.Scanner;

public class Q18_Shopping_Game {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int AayushInput = sc.nextInt();
            int HarshitInput = sc.nextInt();
            printWinner(AayushInput, HarshitInput);

        }
    }

    private static void printWinner(int aayushInput, int harshitInput) {
        int count = 1;
        int AayushSum = 0;
        int HarshitSum = 0;
        while (true) {
            AayushSum += count;
            if (AayushSum >= aayushInput) {
                System.out.println("Harshit");
                return;
            }
            count++;
            HarshitSum += count;
            if (HarshitSum >= harshitInput) {
                System.out.println("Aayush");
                return;
            }
            count++;
        }
    }
}
