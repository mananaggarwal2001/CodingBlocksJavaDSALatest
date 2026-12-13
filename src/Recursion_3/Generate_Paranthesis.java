package Recursion_3;

import java.util.ArrayList;
import java.util.List;

public class Generate_Paranthesis {
    static void main() {
        int n = 3;
        List<String> list = new ArrayList<>();
        generateParenthesis(n, "", 0, 0, list);
        System.out.println(list);
    }

    private static void generateParenthesis(int n, String ans, int openingBraces, int closingBraces, List<String> list) {
        // valid base case for generating answer.
        if (openingBraces == n && closingBraces == n) {
            list.add(ans);
            return;
        }
        // negative base case.
        if (openingBraces > n || closingBraces > n || openingBraces < closingBraces) {
            return;
        }
        generateParenthesis(n, ans + "(", openingBraces + 1, closingBraces, list);
        generateParenthesis(n, ans + ")", openingBraces, closingBraces + 1, list);
    }
}
