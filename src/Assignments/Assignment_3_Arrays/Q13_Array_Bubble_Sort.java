package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q13_Array_Bubble_Sort {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int inputSize = sc.nextInt();
        int[] elements = new int[inputSize];
        for (int i = 0; i < elements.length; i++) {
            elements[i] = sc.nextInt();
        }
        bubbleSort(elements);
    }

    private static void bubbleSort(int[] elements) {
        for (int i = 0; i < elements.length; i++) {
            for (int j = 0; j < elements.length - i - 1; j++) {
                if (elements[j] > elements[j + 1]) {
                    int temp = elements[j];
                    elements[j] = elements[j + 1];
                    elements[j + 1] = temp;
                }
            }
        }
        for (int number : elements) {
            System.out.println(number);
        }
    }
}
