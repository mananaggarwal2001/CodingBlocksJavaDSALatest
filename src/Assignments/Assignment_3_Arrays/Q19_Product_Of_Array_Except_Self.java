package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q19_Product_Of_Array_Except_Self {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        long[] elementArray = new long[size];
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = sc.nextLong();
        }
        printProduct(elementArray);
    }

    private static void printProduct(long[] elementArray) {
        long[] leftArray = new long[elementArray.length];
        leftArray[0] = 1;
        for (int i = 1; i < elementArray.length; i++) {
            leftArray[i] = leftArray[i - 1] * elementArray[i - 1];
        }
        long[] rightArray = new long[elementArray.length];
        rightArray[rightArray.length - 1] = 1;
        for (int i = rightArray.length - 2; i >= 0; i--) {
            rightArray[i] = rightArray[i + 1] * elementArray[i + 1];
        }
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = leftArray[i] * rightArray[i];
        }
        for (long ans : elementArray) {
            System.out.print(ans + " ");
        }
    }
}
