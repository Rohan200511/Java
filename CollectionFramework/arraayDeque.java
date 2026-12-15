package CollectionFramework;

import java.util.*;

public class arraayDeque {
    public static void main(String[] args) {
        Deque<Integer>dq = new ArrayDeque<>();

        dq.offerLast(10);
        dq.offerLast(20);
        dq.offerLast(30);

        dq.offerFirst(5);
        dq.offerFirst(1);

        System.out.println(dq);

        System.out.println(dq.peekFirst());
        System.out.println(dq.peekLast());

        System.out.println(dq.pollFirst());
        System.out.println(dq.pollLast());

        dq.offerFirst(100);
        dq.offerLast(200);

        System.out.println(dq);

        while(!dq.isEmpty()){
            System.out.println(dq.pollLast());
        }

    }
}
