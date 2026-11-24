package Arrays;

import java.util.Scanner;

public class SearchElementInArray {
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {

        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 7};

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the element to find in the array: ");
            int target = sc.nextInt();

            for (int i = 0; i < arr.length; i++) {
                if(arr[i] == target){
                    System.out.println("Element Found! at index: "+i);
                    return;
                }
            }
        }
        System.out.println("Element not found!");
    }
}
