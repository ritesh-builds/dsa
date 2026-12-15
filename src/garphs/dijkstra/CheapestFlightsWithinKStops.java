package garphs.dijkstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class CheapestFlightsWithinKStops {
    class Triplet {
        int node;
        int cost;
        int stops;

        public Triplet(int node, int cost, int stops) {
            this.cost = cost;
            this.node = node;
            this.stops = stops;
        }
    }

    class Pair {
        int node;
        int cost;

        public Pair(int node, int cost){
            this.node = node;
            this.cost = cost;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < flights.length; i++) {
            int from = flights[i][0];
            int to = flights[i][1];
            int price = flights[i][2];

            adj.get(from).add(new Pair(to, price));
        }

        int[] ans = new int[n]; 
        Arrays.fill(ans, Integer.MAX_VALUE);
        ans[src] = 0;

        PriorityQueue<Triplet> pq = new PriorityQueue<>((a, b) -> {
            if(a.stops == b.stops) return a.cost - b.cost;
            return a.stops - b.stops;
        });
        pq.add(new Triplet(src, 0, 0));

        while(!pq.isEmpty()){
            Triplet top = pq.remove();
            int node = top.node;
            int cost = top.cost;
            int stops = top.stops;

            if(stops == k+1) continue;

            for (Pair p: adj.get(node)) {
                int totalCost = p.cost + cost;
                if(ans[p.node] > totalCost){
                    ans[p.node] = totalCost;
                    pq.add(new Triplet(p.node, totalCost, stops+1));
                }
            }
            
        }
        if(ans[dst] == Integer.MAX_VALUE) return -1;
        return ans[dst];
    }
}