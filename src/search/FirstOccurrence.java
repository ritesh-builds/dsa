package search;

import java.util.Arrays;

public class FirstOccurrence {
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, 9, -44, 1,  67, 998, 56};
        Arrays.sort(arr);
        int i = 0, j = arr.length-1;
        int target = 7;

        while(i <= j){
            int mid = i + (j - i) / 2;
            if(target == arr[mid]) {
                i = mid-1;
                System.out.println("Found!");
                return;
            } else if(target < arr[mid]){
                j = mid-1;
            } else {
                i = mid+1;
            }
        }
        System.out.println("Not Found!");
    }
}
