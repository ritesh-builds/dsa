package recursion;

public class CountElementInArrayRecursion {
    static int count(int[] arr, int target, int i, int count){
        if(i >= arr.length) {
            return count;
        }
        if(arr[i] == target){
            count++;
        }
        return count(arr, target, i+1, count);
    }

    public static void main(String[] args) {
        int[] arr = {10,2,73,10,5,16,10,89,99,10};
        int count = 0;
        System.out.println(count(arr, 10, 0, count));
    }
}
