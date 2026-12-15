package garphs.prims;

import java.util.PriorityQueue;

public class MinCosttoConnectAllPoints {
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

    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<Triplet> pq = new PriorityQueue<>((a, b) -> {
            return a.wt - b.wt;
        });
        pq.add(new Triplet(0, -1, 0));
        int sum = 0;
        boolean[] visited = new boolean[points.length];
        // visited[0] = true;
        while(!pq.isEmpty()){
            Triplet top = pq.remove();
            int node = top.node;
            int wt = top.wt;
            // int parent = top.parent;
            
            if (visited[node]) continue;
            visited[node] = true;
            sum += wt;
            for (int i = 0; i < visited.length; i++) {
                if(i == node) continue;
                if(visited[i] == true) continue;
                int x1 = points[node][0];
                int y1 = points[node][1];
                int x2 = points[i][0];
                int y2 = points[i][1];

                int mDist = Math.abs((x2-x1)) + Math.abs(y2-y1);
                pq.add(new Triplet(i, node, mDist));
            }
        }
        return sum;
    }
}
