package CollectionFramework;

import java.util.*;

public class Arrayss {
    public static void main(String[] args) {
        int[] arr = {50, 10, 30, 20, 40};

        Arrays.sort(arr);

        System.out.println(Arrays.binarySearch(arr, 30));
        System.out.println(Arrays.binarySearch(arr, 35));

        int[] nums = Arrays.copyOfRange(arr, 1 , 4);

        Arrays.fill(arr , -1);

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(nums));


        int[][] intervals = {{3, 5}, {1, 8}, {1, 4}, {2, 6}};

        Arrays.sort(intervals , 
            (a , b) -> {
                if(a[0] != b[0]) return Integer.compare(a[0] , b[0]);
                return Integer.compare(b[1], a[1]);
            }
        );

        System.out.println(Arrays.deepToString(intervals));

    }
}
