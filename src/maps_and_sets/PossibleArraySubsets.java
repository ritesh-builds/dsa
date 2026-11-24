package maps_and_sets;

import java.util.ArrayList;
import java.util.List;

public class PossibleArraySubsets {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        generate(arr, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void generate(int[] arr, int index, List<Integer> current, List<List<Integer>> ans) {

        if (index == arr.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Include the current element
        current.add(arr[index]);
        generate(arr, index + 1, current, ans);

        // Exclude the current element
        current.remove(current.size() - 1);
        generate(arr, index + 1, current, ans);
    }
}
