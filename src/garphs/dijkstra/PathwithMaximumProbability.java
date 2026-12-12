package garphs.dijkstra;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

class Pairs implements Comparable<Pairs> {
    int node;
    double prob;

    public Pairs(int node, double prob) {
        this.node = node;
        this.prob = prob;
    }

    public int compareTo(Pairs p){
        if(this.prob == p.prob) return this.node - p.node;
        return Double.compare(this.prob, p.prob);
    }
}

public class PathwithMaximumProbability {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        List<List<Pairs>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            double prob = succProb[i];
            

            adj.get(u).add(new Pairs(v, prob));
            adj.get(v).add(new Pairs(u, prob));
        }

        double[] cost = new double[n];
        cost[start] = 1;
        PriorityQueue<Pairs> pq = new PriorityQueue<>(Collections.reverseOrder()); // maxHeap
        pq.add(new Pairs(start, 1));

        while(!pq.isEmpty()){
            Pairs top = pq.remove();
            int node = top.node;
            double prob = top.prob;

            for(Pairs p: adj.get(node)){
                double totalProb = p.prob * prob;
                if(cost[p.node] > totalProb){
                    cost[p.node] = totalProb;
                    pq.add(new Pairs(p.node, totalProb));
                }
            }
        }
        return cost[end];
    }
}
