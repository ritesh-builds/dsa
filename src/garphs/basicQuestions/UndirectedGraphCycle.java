package garphs.basicQuestions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class UndirectedGraphCycle {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        boolean[] visited = new boolean[adj.size()];
        for (int i = 0; i < visited.length; i++) {
            if(visited[i] == false){
                if(bfs(adj, visited, i) == true){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int start) {
        Queue<Pair> q = new LinkedList<>();
        visited[start] = true;
        q.add(new Pair(start, -1));
        while (q.size() > 0) {
            Pair front = q.remove();
            int node = front.node;
            int parent = front.parent;
            for (int ele : adj.get(node)) {
                if(visited[ele] == false){
                    visited[ele] = true;
                    q.add(new Pair(ele, node));
                } 
                else if (ele != parent) {
                    return true;  // Cycle found
                }
            }
        }
        return false;
    }

    class Pair {
        int node;
        int parent;
        Pair(int node, int parent){
            this.node = node;
            this.parent = parent;
        }
    }
}
