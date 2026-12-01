package Assignments.Assignment_3_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Q4_Array_Target_Sum_Pairs {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int targetNumber = sc.nextInt();
        Arrays.sort(arr);
        printPairs(arr, targetNumber);
    }

    private static void printPairs(int[] arr, int targetNumber) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetNumber) {
                    System.out.println(arr[i] + " and " + arr[j]);
                }
            }
        }
    }
}
