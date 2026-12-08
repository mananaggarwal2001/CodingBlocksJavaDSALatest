package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q13_Strings_Count_Palindromic_SubStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        countPalindromicSubStrings(inputString);
    }

    private static void countPalindromicSubStrings(String inputString) {
        int count = 0;
        for (int length = 1; length <= inputString.length(); length++) {
            for (int j = length; j <= inputString.length(); j++) {
                int i = j - length;
                String subString = inputString.substring(i, j);
                if (checkPalindrome(subString)) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }

    private static boolean checkPalindrome(String subString) {
        int i = 0;
        int j = subString.length() - 1;
        while (i <= j) {
            if (subString.charAt(i) != subString.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}