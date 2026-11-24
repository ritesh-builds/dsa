package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int i = 0;
        solve(nums, i, output, ans);
        return ans;
    }

    private void solve(int[] nums, int i, List<Integer> output, List<List<Integer>> ans) {
        if(i == nums.length){
            ans.add(new ArrayList<>(output));
            return;
        }
        // include-exclude pattern...
        int currValue = nums[i];
        // include...
        output.add(currValue);
        solve(nums, i+1, output, ans);
        // backtracking...
        output.removeLast();
        // while exclude, ignore the same elements and move on to the next element...
        // that exclude logic is based in assumption... that is array must be already sorted...
        while(i + 1 < nums.length && nums[i] == nums[i+1]){
            i++;
        }
        // exclude...
        solve(nums, i+1, output, ans);
    }
}
