package garphs.dijkstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
class Pair {
    int node;
    int time;

    public Pair(int node, int time) {
        this.node = node;
        this.time = time;
    }
}
public class NetworkDelayTime {
    public int networkDelayTime(int[][] times, int n, int src) {
        List<List<Pair>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++) {
            int u = times[i][0]; // kaha se.. 
            int v = times[i][1]; // kah pe..
            int time = times[i][2]; // kitna time lagega..

            adj.get(u).add(new Pair(v, time));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.time - b.time);
        int[] cost = new int[n+1];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;

        pq.add(new Pair(src, 0));

        while(!pq.isEmpty()){
            Pair top = pq.remove();
            int time = top.time;
            int node = top.node;
            if (time > cost[node]) continue;  
            for(Pair p: adj.get(node)){
                int totalTime = p.time + time;
                if(cost[p.node] > totalTime){
                    cost[p.node] = totalTime;
                    pq.add(new Pair(p.node, totalTime));
                }
            }
        }

        int ans = 0;
        for (int i = 1; i < cost.length; i++) {
            if(cost[i] > ans){
                if (cost[i] == Integer.MAX_VALUE) return -1;
                ans = cost[i];
            }
        }
        return ans;
    }
}

/*
    You are given a network of n nodes, labeled from 1 to n. 
    You are also given times, a list of travel times as directed edges 
    times[i] = (ui, vi, wi), where ui is the source node, vi is the target node, and 
    wi is the time it takes for a signal to travel from source to target.

    We will send a signal from a given node k. Return the minimum time it 
    takes for all the n nodes to receive the signal. If it is impossible for all 
    the n nodes to receive the signal, return -1.
*/