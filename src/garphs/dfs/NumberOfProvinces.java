package garphs.dfs;

public class NumberOfProvinces {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        boolean[] visited = new boolean[isConnected.length];
        for (int i = 0; i < visited.length; i++) {
            if(!visited[i]){
                dfs(visited, isConnected, i);
                count++;
            }
        }
        return count;
    }

    private void dfs(boolean[] visited, int[][] isConnected, int i) {
        int n = isConnected.length;
        visited[i] = true;
        for (int j = 0; j < n; j++) {
            if(isConnected[i][j] == 1 && visited[j] == false){
                dfs(visited, isConnected, j);
            }
        }
    }
}
