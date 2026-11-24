package recursion;

public class RecursionOnArrays {
    
    
    public static void printArr(int[] arr, int i){
        if(i == arr.length) return;
        System.out.print(arr[i]+" ");
        printArr(arr, i+1);
    }

    public static boolean exists(int[] arr, int idx, int target){
        if(idx == arr.length) return false;
        if(arr[idx] == target) return true;
        return exists(arr, idx+1, target);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 100;

        System.out.print("Array: ");
        printArr(arr,0);

        System.out.println();
        System.out.println(exists(arr, 0, target));

        
    }
}
