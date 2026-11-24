package sorting;

import java.util.ArrayList;
import java.util.Arrays;

public class CommonElementsInArrary {
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1,  67, 998, 56};
        int[] arr2 = {-10, 66, 70, 90, 78, 1000, 56, 0, 3, 7};

        Arrays.sort(arr);
        Arrays.sort(arr2);

        ArrayList<Integer> list = new ArrayList<>();
        
        int i =  0, j = 0;

        while(i<arr.length && j<arr2.length ){
            if(arr[i] == arr2[j]){
                list.add(arr[i]);
                i++;
                j++;
            } else if(arr[i] < arr2[j]) {
                i++;
            } else if (arr[i] > arr2[j]){
                j++;
            }
        }
        System.out.println(list);
    }
}