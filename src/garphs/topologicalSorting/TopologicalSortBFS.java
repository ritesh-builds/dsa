package garphs.topologicalSorting;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSortBFS {

    static ArrayList<Integer> topoSort(int[][] adj) {

        int n = adj.length;

        // Step 1: Calculate indegree
        int[] indegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int neigh : adj[i]) {
                indegree[neigh]++;
            }
        }

        // Step 2: Push all nodes having indegree 0.
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        // Step 3: BFS
        ArrayList<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            ans.add(node);

            for (int neigh : adj[node]) {

                indegree[neigh]--;

                if (indegree[neigh] == 0) {
                    q.offer(neigh);
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[][] adj = {
                {1, 2},
                {3},
                {3, 4},
                {5},
                {5},
                {}
        };

        ArrayList<Integer> ans = topoSort(adj);

        System.out.print("Topological Sort: ");

        for (int node : ans) {
            System.out.print(node + " ");
        }
    }
}

