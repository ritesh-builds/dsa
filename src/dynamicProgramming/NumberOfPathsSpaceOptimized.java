package dynamicProgramming;

public class NumberOfPathsSpaceOptimized {
    public static int noOfPaths(int m, int n) {
        int[][] dp = new int[2][n];
        // First row: all 1s.
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }
        dp[1][0] = 1;
        for (int i = 1; i < m; i++) {
            if(i%2 == 1) {
            // filling the 1st row.
            for (int j = 1; j < n; j++) {
                dp[1][j] = dp[0][j] + dp[1][j - 1];
            }
        }
        else {
            // filling 0th row.
            for (int j = 1; j < n; j++) {
                dp[0][j] = dp[1][j] + dp[0][j - 1];
            }
        }
            // Copy current row to previous row.
            // for (int j = 0; j < n; j++) {
            //     dp[0][j] = dp[1][j];
            // }
        }
        return Math.max(dp[1][n-1], dp[0][n-1]);
    }

    public static void main(String[] args) {
        System.out.println(noOfPaths(40, 10));
    }
}
