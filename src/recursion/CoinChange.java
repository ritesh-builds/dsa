package recursion;

public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        // i = 0 --> n-1 and amount = amount --> 0.
        long[][] dp = new long[coins.length][amount+1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                dp[i][j] = -1;
            }
        }
        int ans = (int)solve(coins, amount, 0, dp);
        if(ans == Integer.MAX_VALUE) return -1;
        return ans;
    }

    public long solve(int[] coins, int amount, int i, long[][] dp){

        if(coins.length == i) {
            if(amount == 0) return 0; // no more coins needed..
            else return Integer.MAX_VALUE; // not a valid combination..
        }
        if(dp[i][amount] != -1) return dp[i][amount];
        long skip = solve(coins, amount, i+1, dp);
        if(amount - coins[i] < 0) return skip;
        long pick = 1 + solve(coins, amount - coins[i], i, dp);

        return dp[i][amount] = Math.min(skip, pick);
    }
}
