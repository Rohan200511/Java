package CollectionFramework;

import java.util.*;

public class Hash_Set {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 4, 1, 5};
        int[] b = {3, 4, 5, 6, 7};

        Set<Integer>st1 = new HashSet<>();
        Set<Integer>st2 = new HashSet<>();

        for(int x : a){
            st1.add(x);
        }

        for(int y : b){
            st2.add(y);
        }

        System.out.println("Unique Elements of Set1:" );

        for(int x : st1){
            System.out.print(x + " ");
        }
        
        System.out.println();

        System.out.println("Unique Elements of Set2:" );

        for(int x : st2){
            System.out.print(x + " ");
        }

        System.out.println();

        Set<Integer> temp = new HashSet<>(st1);
        temp.retainAll(st2);
        
        System.out.println("Intersection: ");

        for(int x : temp){
            System.out.print(x + " ");
        }

        System.out.println();

        temp.clear();
        temp.addAll(st1);
        temp.addAll(st2);

        System.out.println("Union: ");

        for(int x : temp){
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.println(st1.contains(7));
    }
}
