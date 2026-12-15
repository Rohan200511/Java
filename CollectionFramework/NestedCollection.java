package CollectionFramework;

import java.util.*;

public class NestedCollection {
    public static void main(String[] args) {
        int n = 5;
        int[][] edges = {{0,1}, {0,2}, {1,3}, {2,3}, {3,4}};

        List<List<Integer>>adj = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] it : edges){
            int u = it[0];
            int v = it[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        System.out.println(adj);

        System.out.println();
        System.out.println();

        int[] arr = {10, 15, 20, 25, 30, 35, 40};
        Map<Integer, List<Integer>> mp = new HashMap<>();

        for(int x : arr){
            int rem = x % 3;

            mp.computeIfAbsent(rem , k -> new ArrayList<>()).add(x);
        }

        System.out.println(mp);

    }
}
