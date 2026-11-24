package Arrays;

import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 7};

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the element to find in the array: ");
            int target = sc.nextInt();

            for (int i = 0; i < arr.length; i++) {
                for (int j = i+1; j < arr.length; j++) {
                    if(arr[i] + arr[j] == target){
                        System.out.println("target found!");
                        return;
                    }
                }
            }
        }
        System.out.println("target not found!");
    }
}
