package Heap;

import java.util.Arrays;

class Heap {
    private int[] arr;
    private int idx = 1;
    int peek(){
        if (size() == 0) {
            System.out.println("Exception: Heap is Empty!");
            return -1;
        }
        return arr[1];
    }

    void add(int ele){
        if(idx == arr.length) {
            System.out.println("Exception: Heap is full!");
            return;
        }
        arr[idx++] = ele;
        // rearrangement...
        int root = idx -1;
        while(root != 1){
            int parent = root/2;
            if(arr[root] < arr[parent]) {
                int temp = arr[root];
                arr[root] = arr[parent];
                arr[parent] = temp;
                root= parent;
            }
            else break;
        }
    }

    int remove() {
        if (idx == 1) {
            System.out.println("Exception: Heap is Empty!");
            return -1;
        }

        int min = arr[1];
        arr[1] = arr[idx - 1];
        idx--;

        int root = 1;

        while (root < idx) {
            int left = 2 * root;
            int right = 2 * root + 1;

            if (left >= idx) break;

            int smallest = left;

            if (right < idx && arr[right] < arr[left]) {
                smallest = right;
            }

            if (arr[root] <= arr[smallest]) break;

            int temp = arr[root];
            arr[root] = arr[smallest];
            arr[smallest] = temp;

            root = smallest;
        }

        return min;
    }

    void display(){
        for (int i = 1; i < idx; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    int size(){
        return idx-1;
    }
    Heap(int capacity){
        arr = new int[capacity+1];
        Arrays.fill(arr, Integer.MAX_VALUE);
    }
}

public class MinHeapImplementation {
    public static void main(String[] args) {
        Heap h = new Heap(10);
        h.add(10);
        h.add(15);
        h.add(8);
        h.add(9);
        h.add(4);
        System.out.println(h.peek());
        h.display();
        System.out.println(h.remove());
        h.display();
    }
}
