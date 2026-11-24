package maps_and_sets;

import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
//      String is key and Integer is value.
        map.put("Ritesh", 21);
        map.put("Ishika", 21);
        map.put("Radhika", 21);
        map.put("Jiya", 20);
        map.put("Deepika", 20);

        System.out.println(map);
        System.out.println(map.remove("Ritesh"));
        System.out.println(map);
        System.out.println("Radhika: "+map.get("Radhika"));

        for(String key: map.keySet()){
//            System.out.println( map.getOrDefault(key, 0) );
            System.out.println(key+" female friend and value is: "+map.get(key));
        }

        System.out.println(map.keySet());
        System.out.println( map.getOrDefault("Radhika", 0) );
    }
}
