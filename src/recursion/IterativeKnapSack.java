package recursion;

public class IterativeKnapSack {
    public static void main(String[] args) {

        int[] val = {5, 3, 9, 16};
        int[] wt  = {1, 2, 8, 10};

        int capacity = 8;
        int n = wt.length;

        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int c = 0; c <= capacity; c++) {
                int skip = dp[i - 1][c];
                if (wt[i - 1] > c) {
                    dp[i][c] = skip;
                } else {
                    int pick = val[i - 1] + dp[i - 1][c - wt[i - 1]];
                    dp[i][c] = Math.max(pick, skip);
                }
            }
        }

        System.out.println(dp[n][capacity]);
    }
}