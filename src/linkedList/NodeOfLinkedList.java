package linkedList;

public class NodeOfLinkedList {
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

        System.out.print(a.val+" ");
        System.out.print(a.next.val+" ");
        assert a.next.next != null;
        System.out.print(a.next.next.val+" ");
        System.out.print(a.next.next.next.val+" ");
        System.out.print(a.next.next.next.next.val+" ");

        System.out.print("\n");

        System.out.println(a.next);
        System.out.println(b);

    }
}
