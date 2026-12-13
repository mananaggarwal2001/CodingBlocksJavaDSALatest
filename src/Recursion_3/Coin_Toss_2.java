package Recursion_3;

public class Coin_Toss_2 {
    static void main() {
        // there should be not 2 consecutive heads in the coin toss problem
        int coins = 4;
        String ans = "";
        coinToss(coins, ans);
    }

    private static void coinToss(int coins, String ans) {
        if (coins == 0) {
            System.out.println(ans);
            return;
        }
        // this is the final answer for putting the condition and getting the answer which is done.
        // this will not generate the all the answers for getting the things done.
        if (ans.isEmpty() || ans.charAt(ans.length() - 1) != 'H') {
            coinToss(coins - 1, ans + "H");
        }
        coinToss(coins - 1, ans + "T");
    }
}