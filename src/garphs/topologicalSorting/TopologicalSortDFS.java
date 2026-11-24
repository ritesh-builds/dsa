package garphs.topologicalSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TopologicalSortDFS {
    static ArrayList<Integer> sort(int[][] adj){
        boolean[] visited = new boolean[adj.length];
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < adj.length; i++) {
            if(visited[i] == false){
                dfs(adj, visited, i, ans);
            }
        }
        Collections.reverse(ans);
        return ans;
    }

    private static void dfs(int[][] adj, boolean[] visited, int i, List<Integer> ans) {
        visited[i] = true;
        for (int ele : adj[i]) {
            if (!visited[ele]) {
                dfs(adj, visited, ele, ans);
            }
        }
        ans.add(i);
    }

    public static void main(String[] args) {
        int[][] adj = {
                {1, 2},    // 0 -> 1,2
                {3},       // 1 -> 3
                {3, 4},    // 2 -> 3,4
                {5},       // 3 -> 5
                {5},       // 4 -> 5
                {}         // 5
            };
            System.out.print("Topological sort: ");
        ArrayList<Integer> list = sort(adj);
        for (int ele : list) {
            System.out.print(ele+" ");
        }
    }
}
