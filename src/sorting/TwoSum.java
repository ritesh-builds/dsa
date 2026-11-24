package sorting;

import java.util.Arrays;

public class TwoSum {
    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 0, 67, 998, 56, 0, 1, 7};

        int n = arr.length;

        int target = 10;

        Arrays.sort(arr);

        int i = 0;
        int j = n-1;
       
        while(i < j){
            if(arr[i]+arr[j] == target) {
                System.out.println("Found!");
                return;
            }
            else if(arr[i] + arr[j] > target) j--;
            else if(arr[i] + arr[j] < target) i++;
        }
        System.out.println("Not Found!");
    }
}
