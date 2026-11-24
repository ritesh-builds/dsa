
package recursion;

import java.util.ArrayList;
import java.util.Collections;

public class RatInMazeProblem {

    public ArrayList<String> ratInMaze(int[][] maze) {

        ArrayList<String> ans = new ArrayList<>();

        int n = maze.length;

        if (n == 0 || maze[0][0] == 0 || maze[n-1][n-1] == 0) {
            return ans;
        }

        boolean[][] visitedMaze = new boolean[n][n];

        String path = "";

        solve(maze, 0, 0, n-1, n-1,
                visitedMaze, ans, path);

        Collections.sort(ans);

        return ans;
    }

    private void solve(int[][] maze, int srcX, int srcY, int destX, int destY, boolean[][] visitedMaze, ArrayList<String> ans, String path) {

        // Base case
        if (srcX == destX && srcY == destY) {
            ans.add(path);
            return;
        }

        int n = maze.length;

        visitedMaze[srcX][srcY] = true;

        // UP
        int newX = srcX - 1;
        int newY = srcY;

        if (isSafeToMove(newX, newY, n, maze, visitedMaze)) {
            solve(maze, newX, newY, destX, destY,
                    visitedMaze, ans, path + "U");
        }

        // DOWN
        newX = srcX + 1;
        newY = srcY;

        if (isSafeToMove(newX, newY, n, maze, visitedMaze)) {
            solve(maze, newX, newY, destX, destY,
                    visitedMaze, ans, path + "D");
        }

        // LEFT
        newX = srcX;
        newY = srcY - 1;

        if (isSafeToMove(newX, newY, n, maze, visitedMaze)) {
            solve(maze, newX, newY, destX, destY,
                    visitedMaze, ans, path + "L");
        }

        // RIGHT
        newX = srcX;
        newY = srcY + 1;

        if (isSafeToMove(newX, newY, n, maze, visitedMaze)) {
            solve(maze, newX, newY, destX, destY,
                    visitedMaze, ans, path + "R");
        }

        // Backtracking
        visitedMaze[srcX][srcY] = false;
    }

    private boolean isSafeToMove(int newX, int newY, int n,
                                 int[][] maze,
                                 boolean[][] visitedMaze) {

        // Out of bounds
        if (newX < 0 || newX >= n ||
                newY < 0 || newY >= n) {
            return false;
        }

        // Blocked cell
        if (maze[newX][newY] == 0) {
            return false;
        }

        // Already visited
        if (visitedMaze[newX][newY]) {
            return false;
        }

        return true;
    }
}

