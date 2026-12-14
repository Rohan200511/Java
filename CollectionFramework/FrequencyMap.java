package CollectionFramework;

import java.util.*;

public class FrequencyMap {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 2, 1, 4, 5, 4};

        Map<Integer , Integer> mp = new HashMap<>();

        for(int a : arr){
            mp.put(a , mp.getOrDefault(a, 0) + 1);
        }

        for(Map.Entry<Integer , Integer> it : mp.entrySet()){
            System.out.println(it.getKey() + "->" + it.getValue());
        }

        mp.remove(2);
        System.out.println(mp.getOrDefault(7 , 0));

        int ans = 0 , maxFreq = Integer.MIN_VALUE;

        for(Map.Entry<Integer, Integer> it : mp.entrySet()){
            if(it.getValue() > maxFreq){
                ans = it.getKey();
                maxFreq = it.getValue(); 
            }
        }

        System.out.println("Maximum Frequency is " + maxFreq + " of " + ans);

    }
}
