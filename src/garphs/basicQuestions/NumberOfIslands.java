package garphs.basicQuestions;

import java.util.LinkedList;
import java.util.Queue;

// LeetCode - 200 Number Of Islands.
public class NumberOfIslands {
    public int numIslands(char[][] grid) {

        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == '1' && !visited[i][j]){
                    bfs(i, j, grid, visited);
                    visited[i][j] = true;
                    count++;
                }
            }
        }
        return count;
    }

    class Pair {
        int row;
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }

    private void bfs(int i, int j, char[][] grid, boolean[][] visited) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i, j));
        while (q.size() > 0) {
            Pair front = q.remove();
            int row = front.row;
            int col = front.col;

            if(row > 0){
                // int up = row -1;
                if(visited[row-1][col] == false && grid[row-1][col] == '1'){
                    q.add(new Pair(row-1, col));
                    visited[row-1][col] = true;
                }
            }

            // int down = row +1;
            if((row+1) < m){
                if(visited[row+1][col] == false && grid[row+1][col] == '1'){
                    q.add(new Pair(row+1, col));
                    visited[row+1][col] = true;
                }
            }

            // int left = col -1;
            if(col > 0){
                if(visited[row][col-1] == false && grid[row][col-1] == '1'){
                    q.add(new Pair(row, col-1));
                    visited[row][col-1] = true;
                }
            }

            // int right = col +1;
            if((col + 1) < n){
                if(visited[row][col+1] == false && grid[row][col+1] == '1'){
                    q.add(new Pair(row, col+1));
                    visited[row][col+1] = true;
                }
            }
        }
    }
} 