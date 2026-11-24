package maps_and_sets;

import java.util.HashSet;

public class LongestUniqueSubstring {
    public static int longestUniqueSubstr(String s) {
        HashSet<Character> set = new HashSet<>();
        if(s.isEmpty()) return 0;
        // ulangwar
        int i = 0, j = 0, maxLen = 1;
        while(j < s.length()){
            char ch = s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else {
                int len = j - i;
                maxLen = Math.max(maxLen, len);
                while (s.charAt(i) != s.charAt(j)) {
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
        }
        int len = j - i;
        maxLen = Math.max(maxLen, len);
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(longestUniqueSubstr(""));
    }
}
