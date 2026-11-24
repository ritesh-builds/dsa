package Heap;

import java.util.PriorityQueue;

public class MinimumCostRopes {
    public int minCost(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int ele : arr) {
            pq.add(ele);
        }
        int cost = 0;
        while (pq.size() > 1) {
            int add = pq.remove() + pq.remove();
            cost += add;
            pq.add(add);
        }
        return cost;
    }
}
