package linkedList;

public class ReverseLinkedList {
    public static Node reverseLinkedList(Node head){
        Node curr = head;
        Node prev = null;
        Node fwd = null;

        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }

    public static Node reverseLinkedListRec(Node head){
        if(head.next == null) return head;
        Node a = head.next;
        head.next = null;
        Node b = reverseLinkedListRec(a);
        a.next = head;
        return b;
    }
}
