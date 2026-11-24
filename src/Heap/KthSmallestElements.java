package Heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallestElements {
    public static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); // MaxHeap
        for(int ele: arr){
            pq.add(ele);
            if(pq.size()>k) pq.remove();
        }
        return pq.peek();
    }

    public static void main(String[] args) {
        int[] arr = {1,4,2,5,7,4,8,3,10};
        System.out.println(kthSmallest(arr, 4));
    }
}
