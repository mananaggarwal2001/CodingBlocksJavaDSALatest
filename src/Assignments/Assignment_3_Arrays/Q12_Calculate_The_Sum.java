package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q12_Calculate_The_Sum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] elements = new int[n];
        for (int i = 0; i < elements.length; i++) {
            elements[i] = sc.nextInt();
        }
        int operations = sc.nextInt();
        while (operations-- > 0) {
            int x = sc.nextInt(); // x is the number of steps to go behind.
            int[] newArray = new int[elements.length];
            for (int i = 0; i < elements.length; i++) {
                int difference = i - x;
                if (difference < 0) {
                    newArray[i] = elements[i] + elements[elements.length + difference];
                } else {
                    newArray[i] = elements[i] + elements[difference];
                }
            }
            elements = newArray;
        }
        long sum = 0;
        for (int i = 0; i < elements.length; i++) {
            sum += elements[i];
        }
        System.out.println((int) (sum % (Math.pow(10, 9) + 7)));
    }
}
