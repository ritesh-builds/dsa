package recursion;

class UnboundedKnapsack {
    public static int profit(int[] weight, int[] val, int capacity, int i, int[][] dp){
        if(i == weight.length){
            return 0;
        }

        if(dp[i][capacity] != -1) return dp[i][capacity];

        int skip = 0 + profit(weight, val, capacity, i+1, dp);
        if(weight[i] > capacity){
            return dp[i][capacity] = skip;
        }

        int pick = val[i] + profit(weight, val, capacity-weight[i], i, dp);
        
        return dp[i][capacity] = Math.max(pick, skip);
    }

    public static void main(String[] args) {
        int[] val = {5, 3, 9, 16};
        int[] weight = {1, 2, 8, 10};
        int capacity = 8;
        int n = weight.length;
        int[][] dp = new int[n][capacity+1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                dp[i][j] = -1;
            }
        }
        System.out.println(profit(weight, val, capacity, 0, dp));
    }
}