package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q10_Mummy_motivational_speech {
    // lower triangular matrix has only one thing which is everything which is above the diagonal is to be 0 rest anything can even the 0 thing can happen which doesn't matter at all.
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[][] matrix = new int[size][size];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        checkLowerTriangularMatrix(matrix);
    }

    private static void checkLowerTriangularMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] != 0 && j > i) {
                    System.out.println(false);
                    return;
                }
            }
        }
        System.out.println(true);
    }
}
