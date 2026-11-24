package recursion;

public class PrintArrayUsingRecursion {
    static void printArr(int i, int[] arr){
        if(i >= arr.length+1) return;
        System.out.print(i+" ");
        printArr(i+1, arr);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        printArr(1, arr);
    }
}
