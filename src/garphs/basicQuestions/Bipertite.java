package garphs.basicQuestions;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Bipertite {
    
public boolean isBipartite(int[][] graph) {
    int[] visited = new int[graph.length];
    Arrays.fill(visited, -1);

    for (int i = 0; i < graph.length; i++) {
        if (visited[i] == -1) {
            if (!bfs(graph, visited, i)) {
                return false;
            }
        }
    }

    return true;
}

private boolean bfs(int[][] graph, int[] visited, int i) {
    Queue<Integer> q = new LinkedList<>();
    q.add(i);
    visited[i] = 1;

    while (!q.isEmpty()) {
        int front = q.remove();
        int color = visited[front];

        for (int ele : graph[front]) {
            if (visited[ele] == color) {
                return false;
            }

            if (visited[ele] == -1) {
                visited[ele] = 1 - color;
                q.add(ele);
            }
        }
    }

    return true;
}

}

/*
    There is an undirected graph with n nodes, where each node is numbered between 0 and n - 1. You are given a 2D 
    array graph, where graph[u] is an array of nodes that node u is adjacent to. More formally, for each v in graph[u],
    there is an undirected edge between node u and node v. The graph has the following properties:
    1. There are no self-edges (graph[u] does not contain u).
    2. There are no parallel edges (graph[u] does not contain duplicate values).
    3. If v is in graph[u], then u is in graph[v] (the graph is undirected).
    4. The graph may not be connected, meaning there may be two nodes u and v such that there is no path between them.
    graph is bipartite if the nodes can be partitioned into two independent sets A and B such 
    that every edge in the graph connects a node in set A and a node in set B.

    Return true if and only if it is bipartite.
*/
