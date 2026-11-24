package recursion;

public class PrintSubsets {
    static void subsets(String ans, String s, int idx){
        if(idx == s.length()){
            System.out.println(ans);
            return;
        }
        subsets(ans+s.charAt(idx), s, idx+1); // pick
        subsets(ans, s, idx+1); // skip
    }
    public static void main(String[] args) {
        String s = "Radhika";
        subsets("", s, 0);
    }
}
