package stack;

import java.util.Stack;

public class Stacks {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.add(10);
        st.add(20);
        st.add(30);
        st.add(40);
        st.add(50);
        st.add(60);
        st.add(70);
        System.out.println(st.size());
        System.out.println(st);
        
        reverse(st);
        System.out.println(st);
    }

    private static void reverse(Stack<Integer> st) {
        if(st.size() <= 1) return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st, top);
    }

    private static void pushAtBottom(Stack<Integer> st, int ele) {
        if(st.size() == 0){
            st.push(ele);
            return;
        }
        Stack<Integer> st2 = new Stack<>();
        for (int i = 0; i < st.size(); i++) {
            st2.push(st.pop());
        }
        st.push(ele);
        for (int i = 0; i < st2.size(); i++) {
//            System.out.println(st.peek());
            st.push(st2.pop());
        }
    }
}
