package sorting;

public class BubbleSort {
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 1, 7};
        int n = arr.length;
        System.out.print("Original Array: ");
        printArr(arr);

        for (int i = 0; i < arr.length; i++) {
            int swaps = 0;
            for (int j = 0; j < n-1-i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaps++;
                }
            } 
            if(swaps == 0) break;
        }

        System.out.print("Sorted Array: ");
        printArr(arr);
        
        for (int i = 0; i < arr.length; i++) {
            int swaps = 0;
            for (int j = 0; j < n-1-i; j++) {
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaps++;
                }
            } 
            if(swaps == 0) break;
        }

        System.out.print("reversed Sorted Array: ");
        printArr(arr);
    }
}
