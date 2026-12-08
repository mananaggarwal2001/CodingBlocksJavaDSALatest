package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q2_Finding_CB_Numbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String inputString = sc.next();
        findCBNumbers(inputString);
    }

    private static void findCBNumbers(String inputString) {
        // find subStrings lengthwise.
        int count = 0;
        boolean[] isVisited = new boolean[inputString.length()];
        for (int length = 1; length <= inputString.length(); length++) {
            for (int j = length; j <= inputString.length(); j++) {
                int i = j - length;
                Long number = Long.parseLong(inputString.substring(i, j));
                if (isCBNumbers(number) && alreadyVisited(isVisited, i, j)) {
                    count++;
                    for (int k = i; k < j; k++) {
                        isVisited[k] = true;
                    }
                }
            }
        }
        System.out.println(count);
    }

    private static boolean alreadyVisited(boolean[] isVisited, int i, int j) {
        for (int k = i; k < j; k++) {
            if (isVisited[k]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isCBNumbers(long number) {
        if (number == 0 || number == 1) {
            return false; // not a cb number
        }
        int[] numberArray = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        for (int element : numberArray) {
            if (element == number) {
                return true;
            }
        }
        for (int element : numberArray) {
            if (number % element == 0) {
                return false;
            }
        }
        return true;
    }
}
