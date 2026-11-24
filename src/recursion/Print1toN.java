package recursion;

public class Print1toN {
    static void print1ToN(int count, int n){
        if(count > n) return;
        System.out.println(count);
        print1ToN(count+1, n);
    
    }
    static void printNTo1(int count, int n){
        if(count > n) return;
        printNTo1(count+1, n);
        System.out.println(count);
    }
    public static void main(String[] args) {
        print1ToN(1, 10);
        printNTo1(1, 10);
    }
}
