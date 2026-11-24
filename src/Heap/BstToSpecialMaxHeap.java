package Heap;

import java.util.ArrayList;

public class BstToSpecialMaxHeap {
    static int idx;
    public static void convertToMaxHeap(Node root) {
        idx = 0;
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);
        postorder(root, list);
    }

    private static void postorder(Node root, ArrayList<Integer> list) {
        if(root == null) return;
        postorder(root.left, list);
        postorder(root.right, list);
        root.val = list.get(idx++);
    }

    private static void inorder(Node root, ArrayList<Integer> list) {
        if(root == null) return;
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}
