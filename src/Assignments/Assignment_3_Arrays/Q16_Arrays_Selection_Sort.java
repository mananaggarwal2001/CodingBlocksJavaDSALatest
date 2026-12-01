package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q16_Arrays_Selection_Sort {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elementArray = new int[size];
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = sc.nextInt();
        }
        selectionSort(elementArray);
    }

    private static void selectionSort(int[] elementArray) {
        for (int i = 0; i < elementArray.length; i++) {
            int position = findMinElement(i, elementArray);
            int temp = elementArray[i];
            elementArray[i] = elementArray[position];
            elementArray[position] = temp;
        }

        for (int element : elementArray) {
            System.out.println(element);
        }
    }

    private static int findMinElement(int startingPosition, int[] elementArray) {
        int position = 0;
        int minValue = Integer.MAX_VALUE;
        for (int i = startingPosition; i < elementArray.length; i++) {
            if (minValue > elementArray[i]) {
                minValue = elementArray[i];
                position = i;
            }
        }
        return position;
    }
}
