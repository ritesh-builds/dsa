package recursion;

import java.util.ArrayList;
import java.util.List;

public class Subset {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int i = 0;
        solve(arr, i, output, ans);
        return ans;
    }

    private void solve(int[] arr, int i, List<Integer> output, List<List<Integer>> ans) {
        if(i >= arr.length) {
//            ans.add(output);
            ans.add(new ArrayList<>(output));
            return;
        }

        // include exclude pattern...
        int currValue = arr[i];
        // pick...
        output.add(currValue);

        solve(arr, i+1, output, ans);
        // backtrack...
        output.removeLast();
        //  skip...
        solve(arr, i+1, output, ans);


    }
}
