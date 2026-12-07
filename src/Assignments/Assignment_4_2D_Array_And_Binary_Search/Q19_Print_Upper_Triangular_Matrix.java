package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q19_Print_Upper_Triangular_Matrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[][] array = new int[size][size];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                array[i][j] = sc.nextInt();
            }
        }
        printUpperTriangularMatrix(array);
    }

    private static void printUpperTriangularMatrix(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (j < i) {
                    array[i][j] = 0;
                }
            }
        }
        for (int[] arr : array) {
            for (int element : arr) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
}
