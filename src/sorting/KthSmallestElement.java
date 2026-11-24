package sorting;

public class KthSmallestElement {
    public static int kthElement(int[] arr, int k){
        for (int i = 0; i < k; i++) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;
            for (int j = i; j < arr.length; j++) {
                if(arr[j] < min){
                    min = arr[j];
                    minIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
        return arr[k-1];
    }
    
    public static void main(String[] args) {
        int[] arr = {-10, 66, 7, 90, 0, -44, 1,  67, 998, 56};
        int ans = kthElement(arr, 3);
        System.out.println(ans);
    }
}
