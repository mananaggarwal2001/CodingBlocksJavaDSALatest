package Assignments.Assignment_3_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Q10_Squares_Of_Sorted_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) Math.pow(array[i], 2);
        }
        Arrays.sort(array);
        for (int element : array) {
            System.out.print(element + " ");
        }
    }
}
