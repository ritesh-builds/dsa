package sorting;

public class MergeSort {
    public static void printArr(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {-10, 66, 7, 90, 0, -44, 1, 0, 67, 998, 56, 0, 1, 7};

        System.out.print("Original Array: ");
        printArr(arr);

        mergeSort(arr);
        System.out.print("After sort: ");
        printArr(arr);
        
    }

    private static void mergeSort(int[] arr) {
        int n = arr.length;

        if(n == 1) return;

       // Step-1 Create 2 new Empty Arrays with size n/2 ans n-n/2.

       int[] a = new int[n/2];
       int[] b = new int[n-n/2];

        // Step-2 Copy-paste arr into a and b.

        int idx = 0; // idx travel on arr.

        for(int i = 0; i < a.length; i++){
            a[i] = arr[idx++];
        }

        for (int i = 0; i < b.length; i++) {
            b[i] = arr[idx++];
        }

        //Step-3 Magic-3 
        mergeSort(a);
        mergeSort(b);
        
        // Step-4 Merge 'a' and 'b' into arr.
        merge(a, b, arr);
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
}
