package Arrays;

public class SecondMaximumElementInArray {
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 1, 7};
    
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // calculate max.
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.print("Maximum element in the array is: "+max+"\n");

        // calculate second max.
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > secondMax && arr[i] != max){
                secondMax = arr[i];
            }
        }
        System.out.print("Second maximum element in the array is: "+secondMax);
    }
}
