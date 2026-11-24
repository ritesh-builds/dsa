package recursion;

public class SubsetSum {
    public static void main(String[] args) {
        int[] arr = {5, 3, 9, 16};
        int target = 9;
        int[][] dp = new int[arr.length][target +1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                dp[i][j] = -1;
            }
        }
        System.out.println(solve(arr, target, 0, dp));
    }

    static boolean solve(int[] arr, int target, int i, int[][] dp){
        
        if(i == arr.length){
            if(target == 0) return true;
            else return false;
        }
        
        if(dp[i][target] != -1) {
            if(dp[i][target] == 1) return true;
            else return false;
        }
        
        boolean ans = false;
        boolean skip = solve(arr, target    , i+1, dp);
        
        if(target-arr[i] < 0){
            ans = skip;
        }
        else {
            boolean pick = solve(arr, target-arr[i], i+1, dp);
            ans = pick || skip;
        }
        
        if(ans) dp[i][target] = 1;
        else dp[i][target] = 0;
        
        return ans;
    }
}
