package garphs.prims;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Triplet {
    int node;
    int parent;
    int wt;

    public Triplet(int node, int parent, int wt) {
        this.node = node;
        this.parent = parent;
        this.wt = wt;
    }
}

public class PrimsAlgorithm {

    public static void primsAlgo(int n, int[][] edges) {
        // 1. Build weighted adjacency list: adj.get(u) holds {neighbor, weight}
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], wt = edge[2];
            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt}); // Undirected graph
        }

        boolean[] visited = new boolean[n];
        PriorityQueue<Triplet> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.wt, b.wt));
        List<Triplet> mst = new ArrayList<>();

        // Start from node 0 (do NOT mark visited[0] = true here)
        pq.add(new Triplet(0, -1, 0));
        int sum = 0;

        while (!pq.isEmpty()) {
            Triplet top = pq.remove();
            int node = top.node;
            int parent = top.parent;
            int wt = top.wt;

            // Skip if already included in MST
            if (visited[node]) continue;

            visited[node] = true;
            sum += wt;

            if (parent != -1) {
                mst.add(top);
            }

            // Push all unvisited neighbors into the min-heap
            for (int[] neighbor : adj.get(node)) {
                int adjNode = neighbor[0];
                int edgeWt = neighbor[1];
                if (!visited[adjNode]) {
                    pq.add(new Triplet(adjNode, node, edgeWt));
                }
            }
        }

        System.out.println("Total MST Weight: " + sum);
        System.out.println("MST Edges (parent - node : weight):");
        for (Triplet t : mst) {
            System.out.println(t.parent + " - " + t.node + " : " + t.wt);
        }
    }

    public static void main(String[] args) {
        int n = 5;
        // Each edge is {u, v, weight}
        int[][] edges = {
            {0, 1, 2},
            {0, 2, 1},
            {1, 2, 1},
            {2, 3, 2},
            {3, 4, 1},
            {4, 2, 2}
        };

        primsAlgo(n, edges);
    }
}