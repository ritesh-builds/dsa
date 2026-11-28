package garphs.topologicalSorting;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CourseScheduleII {
    public int[] findOrder(int n, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        boolean[] visited = new boolean[n];
        for (int i = 0; i < prerequisites.length; i++) {
            int b = prerequisites[i][1];   // toh the condition is ki [0,1] 1 ko krne ke liye 0 pehle hona chahiye.
            int a = prerequisites[i][0];  // basically b --> a edge anega ulta given hai.
            adj.get(b).add(a);
            indegree[a]++;
        }

        // kahn's algo..

        Queue<Integer> q =new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(indegree[i] == 0){
                q.add(i);
                visited[i] = true;
            }
        }

        while(!q.isEmpty()){
            int front = q.remove();
            ans.add(front);
            for(int ele: adj.get(front)){
                indegree[ele]--;
                if(indegree[ele] == 0){
                    q.add(ele);
                    visited[ele] = true;  
                }
            }
        }
        int[] ans2 = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            ans2[i] = ans.get(i);
        }
        if(ans.size() != n){
            return new int[0];
        }
        return ans2;
    }
}
