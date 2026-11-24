package Arrays;

public class DublicateElement {
    public static void main(String[] args) {
        int[] arr = {1,7,2,3,7,4,5,6};
        int n = arr.length;
        // Approach - 1 brute force method..
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] == arr[j]){
                    System.out.println("Found! "+arr[j]+" at index "+j);
                    return;
                }
            }
        }

        // Approach - 2
        boolean[] flag = new boolean[arr.length+1];
        for (int i = 0; i < arr.length; i++) {
            int elem = arr[i];
            if(flag[elem] != true){
                flag[elem] = true;
            } else {
                System.out.println("Found! number "+arr[i]+" at index "+i+".");
            }
        }

        // Approach - 3 Most optimized...
        int arraySum = 0;
        int arraySum2 = n*(n + 1)/2;
        for (int i = 0; i < arr.length-1; i++) {
            arraySum = arraySum + arr[i];
        }

        int ans = arraySum2 - arraySum;
        System.out.println(ans);
    }
}
