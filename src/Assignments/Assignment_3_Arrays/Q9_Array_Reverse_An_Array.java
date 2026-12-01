package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q9_Array_Reverse_An_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] elements = new int[size];
        for (int i = 0; i < elements.length; i++) {
            elements[i] = sc.nextInt();
        }
        reverseArray(elements);
        for (int number : elements) {
            System.out.println(number);
        }
    }

    private static void reverseArray(int[] elements) {
        int i = 0, j = elements.length - 1;
        while (i <= j) {
            int temp = elements[i];
            elements[i] = elements[j];
            elements[j] = temp;
            i++;
            j--;
        }
    }
}