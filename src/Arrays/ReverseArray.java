package Arrays;

public class ReverseArray {
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 7};

        System.out.print("Original Array: ");
        printArray(arr);

        int i = 0;
        int j = arr.length-1;

        while (i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        System.out.print("Reversed Array: ");
        printArray(arr);
    }
}
