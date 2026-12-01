package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q5_Array_Max_Value_In_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        findMaxValue(arr);
    }

    private static void findMaxValue(int[] arr) {
        int maxValue = Integer.MIN_VALUE;
        for (int element : arr) {
            maxValue = Math.max(maxValue, element);
        }
        System.out.println(maxValue);
    }
}
