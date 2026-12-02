package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q22_Majority_Element {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elementArray = new int[size];
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = sc.nextInt();
        }
        majorityElement(elementArray);
    }

    private static void majorityElement(int[] elementArray) {
        // moore voting algorithm.
        int count = 1;
        int elementForSelection = elementArray[0];
        for (int i = 1; i < elementArray.length; i++) {
            if (elementArray[i] == elementForSelection) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    elementForSelection = elementArray[i];
                    count = 1;
                }
            }
        }
        System.out.println(elementForSelection);
    }
}
