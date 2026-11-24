package recursion;

public class PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
        int target = 0;

        for(int num : nums) {
            target += num;
        }

        if(target % 2 != 0) return false;

        return solve(nums, target / 2, 0);
    }

    boolean solve(int[] arr, int target, int i) {

        if(target == 0) return true;

        if(i == arr.length) return false;

        // Take
        boolean take = false;

        if(arr[i] <= target) {
            take = solve(arr, target - arr[i], i + 1);
        }

        // Not Take
        boolean notTake = solve(arr, target, i + 1);

        return take || notTake;
    }
}
