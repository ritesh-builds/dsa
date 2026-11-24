package sorting;

public class SelectionSort {

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 0, 67, 998, 56, 0, 1, 7};

        int n = arr.length;

        System.out.print("Original Array: ");
        printArr(arr);

        for (int i = 0; i < n - 1; i++) {

            int min = Integer.MAX_VALUE;
            int minIndex = -1;

            // Find minimum element
            for (int j = i; j < n; j++) {

                if (arr[j] < min) {
                    min = arr[j];
                    minIndex = j;
                }
            }

            // Swap minimum with arr[i]
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        System.out.print("Sorted Array: ");
        printArr(arr);
    }
}