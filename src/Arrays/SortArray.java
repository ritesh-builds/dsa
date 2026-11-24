package Arrays;

public class SortArray {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void sort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        // sort - array in ascending order.
        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 67, 998, 56, 7};
        System.out.print("Array before sort: ");
        printArray(arr);

        System.out.print("Array after sort: ");
        sort(arr);
        printArray(arr);
    }
}
