package recursion;

public class LinearSearch {
    public static int search(int[] arr, int target, int i){
        //  Base case...
        if(i >= arr.length){
            return -1;
        }
        // Processing part...
        if(arr[i] == target){
            return i;
        }
        // recursive calling...
        return search(arr, target, i+1);
    }

    public static void countElementInArray(int[] arr, int i, int target, int count){
        if(i >= arr.length) {
            System.out.println(count);    
            return;
        }

        if(arr[i] == target){
            count = count+1;
        }

        countElementInArray(arr, i+1, target, count);
    }

    public static void main(String[] args) {
        int[] arr = {18, 66, 97, 4, 90, 577, 456, 6879, 4, 976, 687, 35, 4};
        int target = 4;
        
        int index = search(arr, target, 0);

        if(index != -1) {
            System.out.println("Found at index: " + index);
        } else {
            System.out.println("Not found!");
        }

        countElementInArray(arr, 0, target, 0);
    }
}
