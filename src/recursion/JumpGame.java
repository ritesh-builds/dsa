package recursion;

public class JumpGame {
    public boolean canJump(int[] nums) {
        return solve(nums, 0);
    }

    boolean solve(int[] nums, int i){
        // base cases...
        // if I reached at the destination...
        if(i == nums.length-1) return true;
        // if I go outside the array...
        if(i >= nums.length) return false;
        // if I stuck inside the array...
        if(nums[i] == 0) return false;
        // ab main 1 case solve karunga and baaki recursion sambhal lega...
        int jumpVal = nums[i];
        // jumpVal -> max jump possible from the current position.
        boolean overAllAns = false;
        for(int jump = 1; jump <= jumpVal; i++){
            boolean recAns = solve(nums, i + jump);
            overAllAns = (overAllAns || recAns);
        }
        return overAllAns;
    }
}
