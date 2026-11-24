package recursion;

public class MaxElementUsingRecursion {
    // Find Max
    static void findMax(int i, int[] arr, int maxi) {
        if(i >= arr.length) {
            System.out.println("Max value: "+maxi);
            return;
        }

        if(arr[i] > maxi){
            maxi = arr[i];
        }

        findMax(i+1, arr, maxi);
    }
    
    // Find min
    static void findMin(int i, int[] arr, int min) {
        if(i >= arr.length) {
            System.out.println("Min value: "+min);
            return;
        }

        if(arr[i] <= min){
            min = arr[i];
        }

        findMin(i+1, arr, min);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,60,7,8,9,10};
        int maxi = Integer.MIN_VALUE;
        findMax(0, arr, maxi);

        int mini = Integer.MAX_VALUE;
        findMin(0, arr, mini);
    }
}
