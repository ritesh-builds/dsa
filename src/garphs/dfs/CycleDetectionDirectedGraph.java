package garphs.dfs;

import java.util.ArrayList;
import java.util.List;

public class CycleDetectionDirectedGraph {
    static boolean ans = false;
    public boolean canFinish(int n, int[][] prerequisites) {
        ans = true; // true means no cycle..
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            int b = prerequisites[i][1];   // toh the condition is ki [0,1] 1 ko krne ke liye 0 pehle hona chahiye.
            int a = prerequisites[i][0];  // basically b --> a edge anega ulta given hai.
            adj.get(b).add(a);
        }
        boolean[] visited = new boolean[n];
        boolean[] path = new boolean[n];
        for (int i = 0; i < n; i++) {
            if(visited[i] == false) dfs(0, adj, visited, path);
        }
        return ans;
    }
    private void dfs(int i, List<List<Integer>> adj, boolean[] visited, boolean[] path) {
        visited[i] = true;
        path[i] = true;
        for (int ele: adj.get(i)) {
            if(path[ele] = true){
                ans = false;
                return ;
            }
            if(visited[ele] == false) dfs(ele, adj, visited, path);
        }
        path[i] = false;
    }
}
