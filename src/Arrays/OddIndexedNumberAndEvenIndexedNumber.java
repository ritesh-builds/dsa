package Arrays;

public class OddIndexedNumberAndEvenIndexedNumber {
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

        for (int i = 0; i < arr.length; i++) {
            if(i % 2 == 0){
                arr[i] += 10;
            } else  {
                arr[i] *= 2;
            }
        }
        System.out.print("Multiply odd indexed array by 2 and add 10 to even indexed: ");
        printArray(arr);
    }
}
