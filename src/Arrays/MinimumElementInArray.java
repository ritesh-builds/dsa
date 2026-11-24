package Arrays;

public class MinimumElementInArray {
    public static void main(String[] args) {
        int[] arr = {1,-6, 5, 99, 0, 56, 12, 77, -89, 67};

        int min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("The minimum value in the array is: "+min);
    }
}
