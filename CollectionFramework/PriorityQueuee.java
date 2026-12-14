package CollectionFramework;

import java.util.*;

public class PriorityQueuee{
    public static void main(String[] args) {
        int[] arr = {50, 10, 30, 20, 40};

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer>maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        for(int x : arr){
            minHeap.offer(x);
            maxHeap.offer(x);
        }

        while(!minHeap.isEmpty()){
            System.out.print(minHeap.poll() + " ");
        }
        System.out.println();
        while(!maxHeap.isEmpty()){
            System.out.print(maxHeap.poll() + " ");
        }
        System.out.println();

        PriorityQueue<int[]> customHeap = new PriorityQueue<>(
            (a , b) -> {
                if(a[1] != b[1]){
                    return Integer.compare(a[1], b[1]);
                }
                return Integer.compare(b[0], a[0]);
            }
        );
        
        customHeap.offer(new int[]{1, 30});
        customHeap.offer(new int[]{2, 10});
        customHeap.offer(new int[]{3, 20});
        customHeap.offer(new int[]{4, 10});
        
        while(!customHeap.isEmpty()){
            System.out.print(Arrays.toString(customHeap.poll()));
        }

    }
}
