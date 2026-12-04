package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q7_Piyush_And_Magical_Park {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int K = sc.nextInt();
        int S = sc.nextInt();
        char[][] matrix = new char[N][M];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.next().charAt(0);
            }
        }
        piyushAndMagicPark(matrix, K, S);
    }

    private static void piyushAndMagicPark(char[][] matrix, int k, int s) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == '.') {
                    s -= 2;
                } else if (matrix[i][j] == '*') {
                    s += 5;

                } else if (matrix[i][j] == '#') {
                    break;
                }
                if (s < k) {
                    System.out.println("No");
                    return;
                }
                if (j != matrix[0].length - 1) {
                    s--;
                }
            }
        }
        System.out.println("Yes");
        System.out.println(s);
    }
}