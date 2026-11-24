package linkedList;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}

class LinkList{ // user defined data structure
    Node head = null;
    Node tail = null;
    int size;


    void addAtTail(int val) {
        Node temp = new Node(val);
        if(tail == null){
            addAtHead(val);
            return;
        }
        tail.next = temp;
        tail = temp;
        size++;
    }

    void display(){
        if(head == null){
            System.out.println("List is Empty!");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.print("\n");
    }

    public void addAtHead(int val) {
        Node temp = new Node(val);
        if(tail == null){
            head = tail = temp;
            return;
        }
        temp.next = head;
        head = temp;
        size++;
    }

    public void addAtIndex(int val, int idx) {
        Node temp = head;
        Node node = new Node(val);
        if(head == null){
            System.out.println("Linked list is empty!");
            return;
        }
        for(int i = 0; i < idx; i++){
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
        size++;
    }

    public void deleteAtHead() {
        if(head == null){
            System.out.println("Linked list is empty!");
            return;
        }
        head = head.next;
        size--;
    }


    public boolean search(int target) {
        Node temp = head;
        boolean flag = false;
        if(head == null) return false;
        while(temp != null){
            if(temp.val == target){
                flag = true;
            }
            temp = temp.next;
        }
        return flag;
    }

    public void delete(int idx){
        if(idx < 0 || idx >= size){
            System.out.print("Index out of bounds.\n");
            return;
        }
        if(idx == 0){
            deleteAtHead();
            return;
        }
        Node temp = head;
        for (int i = 0; i < idx-1; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        if(idx == size-1){
            tail = temp;
        }
        size--;
    }
    public int getMiddle(){
        int count = 0;
        Node temp = head;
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
    public int getMiddleSlowFast(){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow.val;
    }

    public int kthFromEndOfNode(int k){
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

public class LinkedListDataStructure {

    public static void main(String[] args) {

        LinkList list = new LinkList();

        list.addAtTail(10);
        list.addAtTail(20);
        list.addAtTail(30);
        list.addAtTail(40);
        list.addAtTail(50);

        list.display();

        list.addAtHead(60);

        list.display();
        
        list.addAtIndex(5, 3);
        list.display();

        list.deleteAtHead();

        list.display();

        System.out.println(list.size);

        list.addAtTail(100);
        list.display();

        System.out.println(list.search(0));

        list.delete(3);
        list.display();
        System.out.println(list.getMiddle());
        System.out.println(list.getMiddleSlowFast());

        list.display();
        System.out.println(list.kthFromEndOfNode(3));
    }
}
