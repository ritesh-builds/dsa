package recursion;

public class LookAndSay {
    public static String  countAndSAy(int n){
        if(n==1) return "1";
        String s = countAndSAy(n-1);
        String ans = "";
        int i = 0, j = 0;
        while (j<s.length()){
            if(s.charAt(i) == s.charAt(j)) j++;
            else {
                int freq = j-i;
                ans += freq;
                ans += s.charAt(i);
                i = j;
            }
        }
        int freq = j-i;
        ans += freq;
        ans += s.charAt(i);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(countAndSAy(4));
    }
}
