package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q3_Arrays_Linear_Search {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        long[] arr = new long[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextLong();
        }
        long targetNumber = sc.nextLong();
        targetElement(arr, targetNumber);
    }

    private static void targetElement(long[] arr, long targetNumber) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == targetNumber) {
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);
    }
}
