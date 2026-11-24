package linkedList;

public class MiddleOfLinkedList {
    public int getMiddle(Node head){
        Node temp = head;
        int count = 0;
        int midIdx;
        while(temp != null){
            temp = temp.next;
            count++;
        }
        temp = head;
        if(count %2 == 0){
            midIdx = (count/2)+1;
        }
        else {
            midIdx = count/2;
        }
        for (int i = 0; i < midIdx-1; i++) {
            temp = temp.next;
        }
        return temp.val;
    }

    public int getMiddleSlowFast(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow.val;
    }
}
