package sorting;

public class MoveAllZerosToEnd {
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1,0, 67, 998, 56, 0, 1, 7};
        int n = arr.length;
        System.out.print("Original Array: ");
        printArr(arr);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j] == 0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
                
            }
            
        }

        printArr(arr);
        
    }
}
