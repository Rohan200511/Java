package CollectionFramework;

import java.util.*;

public class queeue {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        Queue<Integer>q = new LinkedList<>();

        for(int x : arr) q.offer(x);

        System.out.println(q.peek());

        int c = 0;

        while(!q.isEmpty() && c < 2){
            System.out.println(q.poll());
            c++;
        }

        q.offer(60);

        System.out.println(q.size());

        while (!q.isEmpty()) {
            System.out.println(q.poll());
        }

        System.out.println(q.peek());
        System.out.println(q.poll());
    }
}
