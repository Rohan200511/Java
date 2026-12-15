package CollectionFramework;

import java.util.*;

public class stacck {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        Stack<Integer>st = new Stack<>();

        for(int x : arr) st.push(x);

        System.out.println(st.peek());

        int count = 0;

        while(!st.isEmpty() && count < 2){
            System.out.println(st.pop());
            count++;
        }

        System.out.println(st.size());

        System.out.println(st.contains(40));

        while(!st.isEmpty()){
            System.out.println(st.pop());
        }

        System.out.println(st.isEmpty());
    }
}
