package BinaryTrees;

import java.util.*;

class Node {
    int val;
    Node left;
    Node right;
    Node(int val) {
        this.val = val;
    }
}

class Pair {
    Node node;
    int level;
    Pair(Node node, int level){
        this.node = node;
        this.level = level;
    }
}

class Quad {
    int max;
    int min;
    int size;
    int sum;
    Quad(int max, int min, int size, int sum){
        this.max = max;
        this.min = min;
        this.size = size;
        this.sum = sum;
    }
}

public class Implementation {
    public static void main(String[] args) {

        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(0);
        Node e = new Node(-1);
        Node f = new Node(6);
        Node g = new Node(9);

        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;
        display(a);

        Node h = new Node(3);
        Node i = new Node(4);
        Node j = new Node(2);
        Node k = new Node(0);
        Node l = new Node(-1);
        Node m = new Node(6);
        Node n = new Node(9);

        h.left = i;
        h.right = j;

        i.left = k;
        i.right = l;

        k.left = n;
        k.right = m;

        System.out.println("\nSize of a tree is: "+size(a));
        System.out.println("Sum of a tree is: "+sum(a));
        System.out.println("Product of a tree is: "+product(a));
        System.out.println("productNonZero of a tree is: "+productNonZero(a));
        System.out.println("Max value: "+maxValue(a));
        System.out.println("levels of a tree: "+level(a));

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<Integer> list3 = new ArrayList<>();

        list1.addAll(preorderTraversal(a));
        list2.addAll(inorderTraversal(a));
        list3.addAll(postorderTraversal(a));

        System.out.println("Preorder traversal list: "+list1);
        System.out.println("Inorder traversal list: "+list2);
        System.out.println("Postorder traversal list: "+list3);

        invertTree(a);
        System.out.print("Inverted tree: ");
        display(a);
        System.out.println();
        System.out.println("Tree A and Tree B is same: "+isSameTree(a,h));

        System.out.print("DFS: ");
        levelOrder(a);
        levelOrderLineWise(a);

        System.out.print("Levels: ");
        nthLevel(a,0, 1);

        System.out.println(path(a));

        System.out.println();

        System.out.println(rightSideView(a));

        flatten(a);

        System.out.println(preOrder(a));
//        System.out.println(InOrder(a));
        System.out.println(postOrder(a));

        System.out.println(boundaryTraversal(a));

        displayMaxMinSizeSum(a);

        System.out.println("Predecessor: "+predecessor(a));
        System.out.println("Successor: "+successor(a));

        System.out.print("MorrisTraversal:");
        morrisTraversal(a);

    }
    static void displayMaxMinSizeSum(Node a){
        System.out.println("Max: "+maxMinSizeSum(a).max);
        System.out.println("Min: "+maxMinSizeSum(a).min);
        System.out.println("Size: "+maxMinSizeSum(a).size);
        System.out.println("Sum: "+maxMinSizeSum(a).size);
    }

    private static void display(Node root) {
        if(root == null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }

    static int size(Node root){
        return (root == null) ? 0 : (1 + size(root.left) + size(root.right));
    }

    static int sum(Node root){
        return (root == null) ? 0 : (root.val + sum(root.left) + sum(root.right));
    }

    static int product(Node root){  
        return (root == null) ? 1 : (root.val * product(root.left) * product(root.right));
    }

    static int productNonZero(Node root){
        if(root == null) return 1;
        if(root.val == 0) return 1;
        return root.val * productNonZero(root.left) * productNonZero(root.right);
    }

    static int maxValue(Node root){
        if(root == null) return Integer.MIN_VALUE;
        int maxLeft = maxValue(root.left);
        int maxRight = maxValue(root.right);
        return Math.max(root.val, Math.max(maxLeft, maxRight));
    }

    static int level(Node root){
        return (root == null) ? 0 :  (1 + Math.max(level(root.left), level(root.right)));
    }

    static List<Integer> inorderTraversal(Node root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        list.addAll(inorderTraversal(root.left));
        list.add(root.val);
        list.addAll(inorderTraversal(root.right));
        return list;
    }

    static List<Integer> preorderTraversal(Node root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        ans.add(root.val);
        ans.addAll(preorderTraversal(root.left));
        ans.addAll(preorderTraversal(root.right));
        return ans;
    }

    static List<Integer> postorderTraversal(Node root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        ans.addAll(postorderTraversal(root.left));
        ans.addAll(postorderTraversal(root.right));
        ans.add(root.val);
        return ans;
    }

    static Node invertTree(Node root){
        if(root == null) return root;
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right); 
        return root;
    }

    static boolean isSameTree(Node p, Node q) {
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;
        if(p.val != q.val) return false;
        if(!isSameTree(p.left, q.left)) return false;
        if(!isSameTree(p.right, q.right)) return false;
        return true;
    }

    static void levelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node front = q.remove();
            System.out.print(front.val+" ");
            if(front.left != null) q.add(front.left);
            if(front.right != null) q.add(front.right);
        }
        System.out.println();
    }

    static void levelOrderLineWise(Node root){
        if(root == null) return;
        Queue<Pair> q = new LinkedList<>();
        int currLevel = 0;
        q.add(new Pair(root, 0));

        while(!q.isEmpty()){
            Pair front = q.remove();
            Node node = front.node;
            int level = front.level;
            if(front.level != currLevel){
                currLevel++;
                System.out.println();
            }
            System.out.print(front.node.val+" ");
            if(node.left != null) q.add(new Pair(node.left, level+1));
            if(node.right != null) q.add(new Pair(node.right, level+1));
        }
        System.out.println();
    }

    static void nthLevel(Node root, int level, int k){
        if(root == null) return;
        if(level == k) System.out.print(root.val+" ");
        nthLevel(root.left, level+1, k);
        nthLevel(root.right, level+1, k);
    }

    static ArrayList<ArrayList<Integer>> path(Node root){
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root, arr, ans);
        return ans;
    }

    static void dfs(Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans) {
        if(root == null) return;
        if(root.left != null && root.right == null){
            arr.add(root.val);
            ArrayList<Integer> list = new ArrayList<>();
            list.addAll(arr);
            ans.add(list);
        }
        arr.add(root.val);
        dfs(root.left, arr, ans);
        dfs(root.right, arr, ans);
        arr.remove(arr.size()-1);
    }
    public static List<Integer> rightSideView(Node root) {
        List<Integer> ans = new ArrayList<>();
        view(root, 0, ans);
        return ans;
    }

    private static void view(Node root, int level, List<Integer> ans) {
        if(root == null) return;
        if(level >= ans.size()) ans.add(root.val);
        else ans.set(level, root.val);
        view(root.left, level + 1, ans);
        view(root.right, level + 1, ans);
    }

    Node lca(Node root, int p, int q){
       if(root == null) return root;
       if(root.val == p || root.val == q) return root;
       boolean pLiesInLeft = exists(root.left, p);
       boolean qLiesInLeft = exists(root.left, q);
       if(pLiesInLeft && !qLiesInLeft) return lca(root, p, q);
       else if(!pLiesInLeft && qLiesInLeft) return lca(root, p, q);
       else return root;
    }

    private boolean exists(Node root, int value) {
        if(root == null) return false;
        if(root.val == value) return true;
        return exists(root.left, value) || exists(root.right, value);
    }

    public static void flatten(Node root){
        if(root == null) return;

        Node lst = root.left;
        Node rst = root.right;

        root.left = null;
        root.right = null;

        flatten(lst);
        flatten(rst);

        root.right = lst;
        Node last = root;

        while(last.right != null) last = last.right;
        last.right = rst;
    }



    public ArrayList<ArrayList<Integer>> printPaths(Node root, int sum) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root, arr, ans, sum);
        return ans;
    }

    private void dfs(Node root, ArrayList<Integer> arr,
                     ArrayList<ArrayList<Integer>> ans, int sum) {
        if (root == null) return;

        arr.add(root.val);
        sum -= root.val;

        if (sum == 0) {
            ans.add(new ArrayList<>(arr));
        }

        dfs(root.left, arr, ans, sum);
        dfs(root.right, arr, ans, sum);

        arr.remove(arr.size() - 1);
    }

    public static ArrayList<Integer> preOrder(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            Node top = st.pop();
            ans.add(top.val);
            if(top.left != null) st.add(top.left);
            if(top.right != null) st.add(top.right);
        }
        return ans;
    }

    public static ArrayList<Integer> postOrder(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            Node top = st.pop();
            if(top.left != null) st.add(top.left);
            if(top.right != null) st.add(top.right);
            ans.add(top.val);
        }
        Collections.reverse(ans);
        return ans;
    }

    public static ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(root.val);
        if(root.left == null && root.right == null) return ans;
        leftBoundary(root.left, ans);
        leafNodes(root, ans);
        rightBoundary(root.right, ans);
        return ans;
    }

     static void leftBoundary(Node root, ArrayList<Integer> ans){
        if(root == null) return;
        if(root.left == null && root.right == null) return;
        ans.add(root.val);
        if(root.left != null) leftBoundary(root.left, ans);
        else leftBoundary(root.right, ans);
    }

    static void leafNodes(Node root, ArrayList<Integer> ans){
        if(root == null) return;
        if(root.left == null && root.right == null) ans.add(root.val);
        leafNodes(root.left, ans);
        leafNodes(root.right, ans);
    }

    static void rightBoundary(Node root, ArrayList<Integer> ans){
        if(root == null) return;
        if(root.left == null && root.right == null) return;
        if(root.right != null) rightBoundary(root.right, ans);
        else rightBoundary(root.left, ans);
        ans.add(root.val);
    }

    public static Quad maxMinSizeSum(Node root){
        if(root == null) return new Quad(Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        Quad lst = maxMinSizeSum(root.left);
        Quad rst = maxMinSizeSum(root.right);
        int max = Math.max(root.val,Math.max(lst.max, rst.max));
        int min = Math.min(root.val,Math.min(lst.min, rst.min));
        int size = 1 + lst.size + rst.size;
        int sum = root.val + lst.sum + rst.sum;
        return new Quad(max,min, size, sum);
    }

    public static Integer predecessor(Node root) {
        if (root == null || root.left == null) return null;
        Node temp = root.left;
        while (temp.right != null) temp = temp.right;
        return temp.val;
    }

    public static Integer successor(Node root) {
        if (root == null || root.right == null) return null;
        Node temp = root.right;
        while (temp.left != null) temp = temp.left;
        return temp.val;
    }

    public static Node pred(Node root){
        if (root == null || root.left == null) return null;
        Node temp = root.left;
        while (temp.right != null) temp = temp.right;
        return temp;
    }

    public static void morrisTraversal(Node root) {
        Node curr = root;
        while (curr != null) {
            if (curr.left == null) {
                System.out.print(" "+curr.val);
                curr = curr.right;
            } else {
                Node pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;       // Create temporary thread
                    curr = curr.left;
                } else {
                    pred.right = null;       // Remove thread
                    System.out.print(" "+curr.val);
                    curr = curr.right;
                }
            }
        }
    }
}
