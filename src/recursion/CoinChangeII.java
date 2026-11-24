package recursion;

public class CoinChangeII {
    // Que says that just tell me the number of ways through which that target amount will be created...
    public static int change(int amount, int[] coins){
        return solve(amount, coins, 0);
    }

    public static int solve(int amount, int[] arr, int i){
        // base case...
        if(amount == 0) {
            return 1;
        }
        // 1 case solved by me and rest of.. solved by the recursion...
        int pick = solve(amount-arr[i], arr, i);
        int skip = solve(amount, arr, i+1);
        return pick + skip;
    }
}
