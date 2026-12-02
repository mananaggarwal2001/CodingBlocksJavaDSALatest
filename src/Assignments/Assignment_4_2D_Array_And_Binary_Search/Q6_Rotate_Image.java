package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q6_Rotate_Image {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int[][] matrix = new int[row][row];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        rotateImage(matrix);
    }

    private static void rotateImage(int[][] matrix) {
        int[][] resultMatrix = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                resultMatrix[i][j] = matrix[j][matrix[0].length - i - 1];
            }
        }
        for (int[] row : resultMatrix) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
}
