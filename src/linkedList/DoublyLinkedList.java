package linkedList;

class ListNode{
    int val;
    ListNode next;
    ListNode prev;
    ListNode(int val){
        this.val = val;
    }
}

class Dll {

    ListNode head;
    ListNode tail;
    int size;

    void insertAtHead(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else {
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }

    void insertAtTail(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }

    void deleteAtHead(){
        if(size == 0){
            System.out.println("List is empty!");
            return;
        }
        if(size == 1) head = tail = null;
        else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    void deleteAtTail(){
        if(size == 0){
            System.out.println("List is empty!");
            return;
        }
        if(size == 1) head = tail = null;
        else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    void insert(int val, int idx){
        if(idx < 0 || idx > size) {
            System.out.println("Invalid Idx!");
            return;
        }
        if(idx == 0) {
            insertAtHead(val);
            return;
        }
        if(idx == size){
            insertAtTail(val);
            return;
        }
        ListNode temp = head;
        ListNode a = new ListNode(val);

        for (int i = 0; i < idx-1; i++) {
            temp = temp.next;
        }
        a.prev = temp;
        a.next = temp.next;
        temp.next = a;
        a.next.prev = a;
        size++;
    }

    void display(){
        ListNode temp = head;
        if(head == null) System.out.println("List is empty!");
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    void displayReverse(){
        ListNode temp = tail;
        if(head == null) System.out.println("List is empty!");
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.prev;
        }
        System.out.println();
    }
}
public class DoublyLinkedList {
    public static void main(String[] args) {
        Dll list = new Dll();
        list.insertAtHead(10);
        list.insertAtHead(20);
        list.insertAtHead(30);
        list.insertAtHead(40);
        list.display();
        list.displayReverse();
        list.deleteAtHead();
        list.deleteAtTail();
        list.display();
        list.insert(2, 2);
        list.display();
    }
}
