package maps_and_sets;

import java.util.HashMap;

public class MaxOccurringChar {
    public static char getMaxOccurringChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                int frequency = map.get(ch);
                map.put(ch, frequency+1);
            }
            else {
                map.put(ch, 1);
            }
        }

        int maxFreq = 1;
        for(char ch: map.keySet()){
            int freq = map.get(ch);
            if(freq > maxFreq) maxFreq = freq;
        }

        char ans  = 'z';
        for(char ch: map.keySet()){
            int freq = map.get(ch);
            if(freq == maxFreq && ch <= ans){
                ans = ch;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(getMaxOccurringChar("honolulu"));
    }
}
