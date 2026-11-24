package sorting;

public class Merge2SortedArrays {
    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void merge(int[] arr, int[] brr, int[] crr){
        int i = 0, j = 0, k = 0;
        while(i < arr.length && j < brr.length){
            if(arr[i] <= brr[j]){
                crr[k] = arr[i];
                k++;
                i++;
            }
            else {
                crr[k] = brr[j];
                k++;
                j++;
            }
        }
        while(i < arr.length){
            crr[k] = arr[i];
            k++;
            i++;
        }
        while(j < arr.length){
            crr[k] = brr[j];
            k++;
            j++;
        }
    }
    public static void main(String[] args) {

        int[] arr = {-44, -10, 0, 0, 0, 1, 1, 7, 7, 5,6 ,66, 67, 90, 998};
        int[] brr = {-44, -10, 0, 0, 0, 1, 1, 7, 7, 5,6 ,66, 67, 90, 998};

        int m = arr.length;
        int n = brr.length;

        int[] crr = new int[m+n];

        merge(arr, brr, crr);

        printArr(arr);
        printArr(brr);
        printArr(crr);

    }
}
