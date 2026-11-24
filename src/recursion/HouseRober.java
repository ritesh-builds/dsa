package recursion;

public class HouseRober {
    public static int rob(int[] arr) {
        return steal(arr, 0);
    }

    
    private static int steal(int[] arr, int i) {
        if(i >= arr.length) return 0;
        // I'll solve 1 case and rest solved by the recursion...
        int pick = arr[i] + steal(arr, i+2);
        int skip = 0 + steal(arr, i+1);
        return Math.max(pick, skip);
    }


    public static void main(String[] args) {
        int[] arr = {1,9,35,49,778,566,83,9};
        System.out.println(rob(arr));
    }
    
}