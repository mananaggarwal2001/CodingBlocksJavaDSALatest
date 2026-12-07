package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Arrays;
import java.util.Scanner;

public class Q18_A_Boolean_Matrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        printBooleanMatrix(matrix);
    }

    private static void printBooleanMatrix(int[][] matrix) {
        int[][] answerMatrix = new int[matrix.length][matrix[0].length];
        int[] rowMatrix = new int[matrix.length * matrix[0].length];
        int[] columnMatrix = new int[matrix.length * matrix[0].length];
        Arrays.fill(rowMatrix, -1);
        Arrays.fill(columnMatrix, -1);
        int position = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 1) {
                    rowMatrix[position] = i;
                    columnMatrix[position] = j;
                    position++;
                }
            }
        }
        for (int i = 0; i < rowMatrix.length; i++) {
            if (rowMatrix[i] == -1) {
                continue;
            }
            for (int j = 0; j < matrix.length; j++) {
                answerMatrix[j][columnMatrix[i]] = 1;
            }
            for (int j = 0; j < matrix[0].length; j++) {
                answerMatrix[rowMatrix[i]][j] = 1;
            }
        }
        for (int i = 0; i < answerMatrix.length; i++) {
            for (int j = 0; j < answerMatrix[0].length; j++) {
                System.out.print(answerMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
