package Assignments.Assignment_3_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Q2_Arrays_Target_Sum_Triplets {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int targetNumber = sc.nextInt();
        Arrays.sort(arr);
        printTriplets(arr, targetNumber);
    }

    private static void printTriplets(int[] arr, int targetNumber) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == targetNumber) {
                        System.out.println(arr[i] + ", " + arr[j] + " and " + arr[k]);
                    }
                }
            }
        }
    }

}
