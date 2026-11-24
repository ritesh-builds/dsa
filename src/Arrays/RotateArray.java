package Arrays;

import java.util.Scanner;

public class RotateArray {
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void reverse(int[] arr, int start, int end){

        int i = start;
        int j = end;

        while (i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number d: ");
            int d = sc.nextInt();


            int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56};

            int n = arr.length;
            d = d% n;

            System.out.print("Original Array: ");
            printArray(arr);

            reverse(arr, 0, d-1);
            reverse(arr, d, n-1);
            reverse(arr, 0, n-1);

            System.out.print("Rotated Array: ");
            printArray(arr);
        }
    }
}