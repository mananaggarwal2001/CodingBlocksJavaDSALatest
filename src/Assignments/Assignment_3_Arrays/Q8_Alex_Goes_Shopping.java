package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q8_Alex_Goes_Shopping {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int numberOfFlowers = sc.nextInt();
        int[] prices = new int[numberOfFlowers];
        for (int i = 0; i < prices.length; i++) {
            prices[i] = sc.nextInt();
        }
        int q = sc.nextInt();
        while (q-- > 0) {
            int amount = sc.nextInt();
            int k = sc.nextInt();
            int count = 0;
            for (int i = 0; i < prices.length; i++) {
                if (amount % prices[i] == 0) {
                    count++;
                }
            }
            if (count >= k) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}