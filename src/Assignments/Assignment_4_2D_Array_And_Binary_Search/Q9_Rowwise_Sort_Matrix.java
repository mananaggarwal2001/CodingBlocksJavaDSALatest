package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Arrays;
import java.util.Scanner;

public class Q9_Rowwise_Sort_Matrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int[][] matrix = new int[row][column];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        sortMatrix(matrix);
    }

    private static void sortMatrix(int[][] matrix) {
        for (int[] arr : matrix) {
            Arrays.sort(arr);
        }
        for (int[] arr : matrix) {
            for (int element : arr) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
}
