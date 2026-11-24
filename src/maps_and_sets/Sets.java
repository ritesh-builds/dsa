package maps_and_sets;

import java.util.HashSet;

public class Sets {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(77);
        set.add(65);
        set.add(15);
        set.add(5);
        set.add(21);
        set.add(11);
        set.add(41);

        for(int ele: set){
            System.out.print(2*ele+" ");
        }

        System.out.println("\nSize: "+set.size());
        System.out.println("2 contains: "+set.contains(2));
        set.remove(21);
        System.out.println("21 contains: "+set.contains(21));
        System.out.println("Size: "+set.size());
    }
}
