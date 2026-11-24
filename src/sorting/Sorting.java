package sorting;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = {1,7,2,3,7,4,5,6};
        int n = arr.length;

        for (int j = 0; j < arr.length; j++) {
            for (int i = 0; i < n-1-i; i++) {
                if(arr[i] > arr[i+1]){
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                }
            } 
        }
    }
}
