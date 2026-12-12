package garphs.dijkstra;

import java.util.*;

class Pair {
    int node;
    int dist;

    public Pair(int node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

public class DijkstraAlgo {
    
    public static int[] dijkstra(ArrayList<ArrayList<Pair>> adj){
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
        int[] cost = new int[adj.size()];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[0] = 0;

        pq.add(new Pair(0, 0));

        while(!pq.isEmpty()){
            Pair top = pq.remove();

            // if (top.dist > cost[top.node]) {
            //     continue;
            // }

            for(Pair p: adj.get(top.node)){
                int totalDist = p.dist + top.dist;
                if(cost[p.node] > totalDist){
                    cost[p.node] = totalDist;
                    pq.add(new Pair(p.node, totalDist));
                }
            }
        }
        return cost;
    }
    
    public static void main(String[] args){ 
        
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>(List.of(
            new ArrayList<>(List.of(new Pair(1, 30), new Pair(4, 5), new Pair(3, 20))),
            new ArrayList<>(List.of(new Pair(0, 30), new Pair(2, 4))),
            new ArrayList<>(List.of(new Pair(1, 4), new Pair(3, 7), new Pair(4, 8))),
            new ArrayList<>(List.of(new Pair(0, 20), new Pair(2, 7), new Pair(4, 6))),
            new ArrayList<>(List.of(new Pair(0, 5), new Pair(2, 8), new Pair(3, 6)))
        ));

        System.out.println(Arrays.toString(dijkstra(adj)));
    }
}

