package recursion;

import java.util.Arrays;

public class BinarySearchRecursion {

    static int search(int[] arr, int target) {
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == arr[mid]) {
                return mid;
            }
            else if (target < arr[mid]) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return -1;
    }

    static int search(int[] arr, int target, int left, int right){
        int mid = left + (right - left) / 2;
        if(left > right) return -1;
        
        if(target == arr[mid]) {
            return mid;
        }

        else if(target > arr[mid]){
            left = mid + 1;
        }

        else {
            right = mid - 1;
        }

        return  search(arr, target, left, right);
    }

    public static void main(String[] args) {
        int[] arr = {10, 2, 73, 10, 5, 16, 10, 89, 99, 10};

        System.out.println(search(arr, 73));
        Arrays.sort(arr);

        System.out.println(search(arr, 73, 0, arr.length - 1));
    }
}
