package garphs.topologicalSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class EventualSafeNodes {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        // reverse the given graph..
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[n];
        for(int i = 0; i < n; i++){
            for(int ele: graph[i]){
                // in original graph, edge is from i to ele..
                // in reversed graph it will be from ele to i..
                adj.get(ele).add(i);
                indegree[i]++;
            }
        }
        // now, apply khan's algorithm..
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(indegree[i] == 0) q.add(i);
        }
        while(!q.isEmpty()){
            int front = q.remove();
            ans.add(front);
            for(int ele: adj.get(front)){
                indegree[ele]--;
                if(indegree[ele] == 0) q.add(ele);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
