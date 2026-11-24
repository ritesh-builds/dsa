package garphs.dfs;

public class NumberOfIslands{
    public int numIslands(char[][] grid) {
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == '1' && visited[i][j] == false){
                    dfs(i, j, grid, visited);
                    visited[i][j] = true;
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int i, int j, char[][] grid, boolean[][] visited) {
        int m = grid.length;
        int n = grid[0].length;

        // yeh chack krta hai boundation of the grid agar koi bhi value of i,j out of bound hogi return.
        if(i < 0 || i >= m || j < 0 || j >= n) return;

        // that means jispe maine visit kiya hai woh '0' hai ya already visited hai toh return karr jaao.
        if(grid[i][j] == '0' || visited[i][j] == true) return; 

        visited[i][j] = true;

        dfs(i - 1, j, grid, visited); // up
        dfs(i + 1, j, grid, visited); // down
        dfs(i, j - 1, grid, visited); // left
        dfs(i, j + 1, grid, visited); // right
    }
}