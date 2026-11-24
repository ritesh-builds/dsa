package Arrays;

public class Array {
    public static void main(String[] args) {
        int[] arr = new int[10+1];
        for(int i = 1; i < arr.length; i++){
            arr[i] = i * 2;
            System.out.println(arr[i]);
        }
    }
}
