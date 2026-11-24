package stack;

class Node {
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class MyStack {
    Node head;
    int len;

    int peek(){
        if(head == null){
            System.out.println("Stack is Empty!");
            return -1;
        }
       return head.val;
    }

    int pop(){
        if(head == null){
            System.out.println("Stack is Empty!");
            return -1;
        }
        int ans = head.val;
        head = head.next;
        len--;
        return ans;
    }

    void push(int val){
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
        len++;
    }

    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
    }

    int size(){
        return len;
    }
}
public class LinkedListImplementationStack {
    public static void main(String[] args) {
        MyStack st = new MyStack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        st.display();
        System.out.println("\nSize: "+st.size());

        System.out.println(st.peek());
        st.push(70);
        System.out.println(st.pop());
        st.display();
    }
}
