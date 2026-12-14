package CollectionFramework;

import java.util.*;

public class TreeMap_Set {
    public static void main(String[] args) {
        
        int[] arr = {50, 10, 30, 20, 40, 30, 20};
        TreeSet<Integer> st = new TreeSet<>();
        TreeMap<Integer, Integer> mp = new TreeMap<>();

        System.out.println("-------------TreeSet---------");
        for(int x : arr) st.add(x);

        for(int x : st) System.out.print(x + " ");
        System.out.println();

        System.out.println(st.ceiling(25));
        System.out.println(st.floor(25));
        System.out.println(st.higher(30));
        System.out.println(st.lower(30));

        st.removeFirst();
        st.removeLast();

        System.out.println(st);

        System.out.println("------TreeMap------");

        for(int x : arr) mp.put(x , mp.getOrDefault(x , 0) + 1);

        System.out.println(mp);

        System.out.println(mp.firstKey());
        System.out.println(mp.lastKey());

        System.out.println(mp.ceilingKey(25));
        System.out.println(mp.floorKey(25));
    }
}
