import java.util.*;
public class priorityQueue {
    public static void main(String args[]){
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq.peek());//5 smallest number
        System.out.println(pq);//gurantee- topmost priority element will be processed
        System.out.println(pq.poll());//5
        System.out.println(pq.peek());//7
        System.out.println(pq);
        //this is my min priority queue


        //hum max priority bhi bna skte hai
//         PriorityQueue<Integer>pq = new PriorityQueue<>(Comparator.reverseOrder());
//         // ab hmari jo queue h vo max ko priority degi
//         pq.add(10);
//         pq.add(5);
//         pq.add(7);
//        System.out.println(pq.peek());//10
//         System.out.println(pq);//10 5 7
//         System.out.println(pq.poll());//10
//         System.out.println(pq.peek());//7
//         System.out.println(pq);//7 5

   }
 }
