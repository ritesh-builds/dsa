package maps_and_sets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class Pair {
    int dist;
    Node node;
    Pair(Node node, int dist){
        this.node  = node;
        this.dist = dist;
    }

    Pair(Node node){
        this.node = node;
    }
}

public class TopViewTree {
    public ArrayList<Integer> topView(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();  // <horizontal dist, node val>
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        int minDist = Integer.MAX_VALUE, maxDist = Integer.MIN_VALUE;
        while(!q.isEmpty()){
            Pair front = q.remove();
            Node node = front.node;
            int dist = front.dist;
            minDist = Math.min(dist, minDist);
            maxDist = Math.max(dist, maxDist);
            if(!map.containsKey(dist)) map.put(dist, node.data);
            if(node.left != null) q.add(new Pair(node.left, dist - 1));
            if(node.right != null) q.add(new Pair(node.right, dist + 1));
        }
        for (int i = minDist; i <= maxDist; i++) {
            list.add(map.get(i));
        }

        return list;
    }
}
