package Arrays;
// import java.util.*;
public class PassingArraysToMethods {
    public static void main(String[] args) {
        int[] arr = {1,3,2,5,2,9};

        int x = 10;

        changeX(x);
        change(arr);
        System.out.println(x);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // int[] deepArray = Arrays.copyOf(arr, arr.length);
    }

    public static void change(int[] arr) {
        arr [2] = 20;
    }
    public static void changeX(int x) {
        x = 20;
    }

    // Non-primitive data types always create a shallow copy because if we change the array but the function then the main array will also change.
}
