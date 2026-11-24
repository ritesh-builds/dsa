package recursion;

public class ElementSearchInArrayRecursion {

    static void find(int[] arr, int target, int i){
        if(i >= arr.length) return;
        if(arr[i] == target){
            System.out.println("Target found!");
            return;
        }

        find(arr, target, i+1);
    }

    static int findTarget(int[] arr, int target, int i){
        if(i >= arr.length) {
            return -1;
        }
        if(arr[i] == target){
            return i+1;
        }

        int ans = findTarget(arr, target, i+1);
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        find(arr, 7, 0);

        System.out.println("Element found at index: "+findTarget(arr, 7, 0));
    }
}
