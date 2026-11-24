package maps_and_sets;

import java.util.HashMap;

public class ArraySubSet {
    public boolean isSubset(int[] a, int[] b) {
        HashMap<Integer, Integer> mapA = new HashMap<>();
        for(int ele: a){
           if (mapA.containsKey(ele)){
               int freq = mapA.get(ele);
               mapA.put(ele, freq + 1);
           } else {
               mapA.put(ele, 1);
           }
        }

        HashMap<Integer, Integer> mapB = new HashMap<>();
        for(int ele: b){
            if (!mapA.containsKey(ele)) return false;
            if (mapB.containsKey(ele)){
               int freq = mapB.get(ele);
               mapB.put(ele, freq + 1);
            } else {
               mapB.put(ele, 1);
           }
        }

        for(int ele: mapB.keySet()){
            int freqB = mapB.get(ele);
            int freqA = mapA.get(ele);

            if(freqA == freqB) return true;
        }
        return false;
    }
}
