package maps_and_sets;
import java.util.HashSet;

public class TwoSum {
    static boolean twoSum(int[] arr, int target) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele: arr){
            int rem = target - ele;
            if(set.contains(rem)) return true;
            set.add(ele);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr =  {1,10,44,7,38,56,97,85,26};
        System.out.println(twoSum(arr, 153));
    }
}
