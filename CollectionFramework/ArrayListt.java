package CollectionFramework;

import java.util.*;

public class ArrayListt {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(30);
        arr.add(20);
        arr.add(50);
        arr.add(40);
        System.out.println(arr);
        arr.set(2 , 100);
        System.out.println(arr);
        arr.remove(Integer.valueOf(50));
        System.out.println(arr);
        arr.add(0 , 5);
        System.out.println(arr);

        Collections.sort(arr , Collections.reverseOrder());

        System.out.println(arr);
    }
}
