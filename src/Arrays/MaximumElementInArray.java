package Arrays;

public class MaximumElementInArray {
    public static void main(String[] args) {
        int[] arr = {1,-6, 5, 99, 0, 56, 12, 77, -89, 67};

        int max = Integer.MIN_VALUE;

        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("The maximum element of array is: "+max);
    }
}
