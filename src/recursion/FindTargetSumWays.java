package recursion;

public class FindTargetSumWays {
    public int findTargetSumWays(int[] arr, int target) {
        return ways(arr, target, 0);
    }

    public int ways(int[] arr, int target, int i) {
        if(i == arr.length) {
            if(target == 0) return 1; // 1 valid way..
            else return 0;
        }
        int add = ways(arr, target-arr[i], i+1);
        int sub = ways(arr, target+arr[i], i+1);
        return add + sub;
    }
}
