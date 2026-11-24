package maps_and_sets;

import java.util.HashMap;

public class Anagram {
    public boolean isAnagram(String a, String b) {
        HashMap<Character, Integer> mapB = new HashMap<>();
        HashMap<Character, Integer> mapA = new HashMap<>();

        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);

            if (mapA.containsKey(ch)) {
                int freq = mapA.get(ch);
                mapA.put(ch, freq + 1);
            } else {
                mapA.put(ch, 1);
            }
        }

        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);

            if (mapB.containsKey(ch)) {
                int freq = mapB.get(ch);
                mapB.put(ch, freq + 1);
            } else {
                mapB.put(ch, 1);
            }
        }

        if (a.length() != b.length()) return false;

        for (char ele : mapB.keySet()) {
            if (!mapA.containsKey(ele)) return false;

            int freqB = mapB.get(ele);
            int freqA = mapA.get(ele);

            if (freqA != freqB) return false;
        }

        return true;
    }
}
