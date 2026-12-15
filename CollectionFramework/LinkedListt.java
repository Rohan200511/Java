package CollectionFramework;

import java.util.*;

public class LinkedListt {
    public static void main(String[] args) {
        LinkedList<Integer>ll = new LinkedList<>();

        ll.offer(10);
        ll.offer(20);
        ll.offer(30);
        ll.offer(40);

        ll.offerFirst(5);
        ll.add(2 , 15);

        System.out.println(ll);

        System.out.println(ll.pollFirst());
        System.out.println(ll.pollLast());

        ll.set(1 , 100);
        ll.remove(Integer.valueOf(30));

        System.out.println(ll);
    }
}
