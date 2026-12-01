package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q11_Sort_Just_0_And_1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elements = new int[size];
        for (int i = 0; i < elements.length; i++) {
            elements[i] = sc.nextInt();
        }
        sortElements(elements);
        for (int resultElement : elements) {
            System.out.print(resultElement + " ");
        }
    }

    private static void sortElements(int[] elements) {
        int[] elementArray = new int[2];
        for (int i = 0; i < elements.length; i++) {
            elementArray[elements[i]]++;
        }
        int elementPointer = 0;
        for (int i = 0; i < elements.length; i++) {
            elements[i] = elementPointer;
            elementArray[elementPointer]--;
            if (elementArray[elementPointer] == 0) {
                elementPointer++;
            }
        }
    }
}