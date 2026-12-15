package CollectionFramework;

import java.util.*;

class Pair{
    int first;
    int second;

    Pair(int first , int second){
        this.first = first;
        this.second = second;
    }
}

public class WeightedGraph {
    public static void main(String[] args) {
        int n = 4;

        int[][] edges = {{0, 1, 10},{0, 2, 20},{1, 2, 5},{2, 3, 15}};
        
        List<List<Pair>>adj = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new Pair(v , w));
            adj.get(v).add(new Pair(u , w));
        }

        for(int i = 0 ; i < n ; i++){
            System.out.print(i + "->");

            for(Pair p : adj.get(i)){
                System.out.print("{" + p.first + " " + p.second + "} ");
            }
            System.out.println();
        }
    }
}
