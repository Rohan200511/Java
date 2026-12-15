package CollectionFramework;

import java.util.*;

public class collection {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(Arrays.asList(50, 10, 30, 20, 40, 20));

        System.out.println(Collections.min(arr));
        System.out.println(Collections.max(arr));
        System.out.println(Collections.frequency(arr, 20));
        Collections.sort(arr);
        System.out.println(arr);
        System.out.println(Collections.binarySearch(arr, 30));
        Collections.swap(arr , 0 , arr.size() - 1);
        System.out.println(arr);
        Collections.reverse(arr);
        System.out.println(arr);
        Collections.rotate(arr , 2);
        System.out.println(arr);
    }
}
