package recursion;

public class MinimizeTheDifference {
    public int minimizeTheDifference(int[][] mat, int target) {
        int row = 0;
        int sum = 0;
        return solve(sum, target, mat, row);
    }

    public int solve(int sum, int target, int[][] mat, int row){
        // base case...
        if(row >= mat.length) {
            // invalid row
            // sum is ready.
            // calculate the diff btw the target and the sum...
            // store and return the minimum absolute difference...
            return Math.abs(target - sum);
        }
        // 1. case solve my me and rest of that is solved by the recursion...
        int mini = Integer.MAX_VALUE;
        for(int num: mat[row]){
            int ans = solve(sum + num, target, mat, row+1);
            mini = Math.min(mini, ans);
        }
        return mini;
    }
}
