package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q1_Inverse_Of_An_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        findInverseOfArray(arr);
    }

    private static void findInverseOfArray(int[] arr) {
        int count = 0;
        int[] resultArray = new int[arr.length];
        for (int i = 0; i < resultArray.length; i++) {
            resultArray[arr[i]] = count;
            count++;
        }
        for (int element : resultArray) {
            System.out.print(element + " ");
        }
    }
}