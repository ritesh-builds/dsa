package maps_and_sets;

import java.util.HashSet;

public class CountDistinctElements {
    public int countDistinct(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        return set.size();
    }
}
