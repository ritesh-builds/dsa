package search;

public class MatrixSearch {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},  // Row 0
            {4, 5, 6},  // Row 1
            {7, 8, 9}   // Row 2
        };

        int target = 7;
        int rows = arr.length;
        int cols = arr[0].length;
        int lo = 0;
        int hi = rows*cols-1;

        while(lo<=hi){
            int mid = (lo + hi)/2;
            int midRow = mid/cols;
            int midCols = mid%cols;
            if(arr[midRow][midCols] == target){
                System.out.println("Found!");
                return;
            } else if (arr[midRow][midCols]>target) {
                hi = mid-1;
            } else if(arr[midRow][midCols]<target) {
                lo = mid+1;
            }
        }   
        System.out.println("Not Found!");
    }
}
