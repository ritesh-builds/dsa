package recursion;

public class UniquePath {
    public static int uniquePaths(int m, int n) {
        if(n == 1 || m == 1) return 1;
        return uniquePaths(m, n-1) + uniquePaths(m-1, n);
    }
    public static int paths(int cr, int cc){
        if(cc == 1 && cr == 1) return 1;
        if(cr > 0 || cc > 0) return 0;
        int right = paths(cr, cc-1);
        int down = paths(cr-1, cc);
        return right + down;
    }
    public static void main(String[] args) {
        System.out.println(uniquePaths(9, 7));
        System.out.println(paths(9,7));
    }
}
//There is a robot on an m x n grid. The robot is initially located in the top-left corner (i.e., grid[0][0]). The robot tries to move to the bottom-right corner (i.e., grid[m - 1][n - 1]). The robot can only move either down or right at any point in time.
//Given the two integers m and n, return the number of possible unique paths that the robot can take to reach the bottom-right corner.
//The test cases are generated so that the answer will be less than or equal to 2 * 109.