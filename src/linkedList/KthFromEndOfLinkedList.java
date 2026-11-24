package linkedList;

public class KthFromEndOfLinkedList {
    public static int kthFromEndOfNode(Node head, int k){
        Node slow = head;
        Node fast = head;

        for (int i = 0; i < k; i++) {
            if(fast == null) return -1;
            fast = fast.next;
        }

        while(fast != null){
            fast = fast.next;
            slow = slow.next;
        }

        return slow.val;
    }
}
