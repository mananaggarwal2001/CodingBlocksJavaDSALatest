package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q17_Array_Insertion_Sort {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elementArray = new int[size];
        for (int i = 0; i < elementArray.length; i++) {
            elementArray[i] = sc.nextInt();
        }
        insertionSort(elementArray);
    }

    private static void insertionSort(int[] elementArray) {
        for (int i = 1; i < elementArray.length; i++) {
            insertLastElement(elementArray, i);
        }
        for (int element : elementArray) {
            System.out.print(element + " ");
        }
    }

    private static void insertLastElement(int[] elementArray, int elementIndex) {
        int item = elementArray[elementIndex];
        int j = elementIndex - 1;
        while (j >= 0 && elementArray[j] > item) {
            elementArray[j + 1] = elementArray[j];
            elementArray[j] = item;
            j--;
        }
    }
}
