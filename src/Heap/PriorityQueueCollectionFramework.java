package Heap;

import java.util.PriorityQueue;
//  Kaise pata lage ki sawaal HEAP ka hai?
//  1. kth — Smallest, Largest, Closest, Most Frequent
//  2. Continuous Sorting
public class PriorityQueueCollectionFramework {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(100);
        pq.add(-20);
        pq.add(30);
        pq.add(40);
        pq.add(5);
        System.out.println(pq.peek());

        for(int ele: pq){
            System.out.print(" "+ele);
        }
    }
}
