package linkedList;



public class DisplayLinkedList {

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.print("\n");
    }

    public static void displayRec(Node head){
        if(head == null) return;
        System.out.print(head.val+" ");
        display(head.next);
    }

    public static int get(Node head, int idx){
        Node temp = head;
        for (int i = 0; i < idx; i++) {
            temp = temp.next;
        }
        return temp.val;
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = null;

        System.out.print("Display via while loop: ");
        display(a);

        System.out.print("Display via recursion: ");
        displayRec(a);

        System.out.println("element: "+get(a, 0));
    }
}
