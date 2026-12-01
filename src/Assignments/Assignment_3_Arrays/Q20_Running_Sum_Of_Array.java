package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q20_Running_Sum_Of_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elementArray = new int[size];
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = sc.nextInt();
        }
        runningSumOfArray(elementArray);
    }

    private static void runningSumOfArray(int[] elementArray) {
        for (int i = 1; i < elementArray.length; i++) {
            elementArray[i] = elementArray[i - 1] + elementArray[i];
        }
        for (int ans : elementArray) {
            System.out.print(ans + " ");
        }
    }
}
