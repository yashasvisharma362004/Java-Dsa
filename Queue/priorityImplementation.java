import java.util.*;
public class priorityImplementation {
    public static void main(String[] args) {
        PriorityQueue<Integer>pq = new PriorityQueue<>(Collections.reverseOrder());
        //this is my max heap
        //if i want to make min heap do this
        PriorityQueue<Integer>pq1 = new PriorityQueue<>();
        pq.add(10);
        pq.add(5);
        pq.add(7);
        pq.add(20);
        pq.add(50);
        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }
        pq1.add(100);
        pq1.add(20);
        pq1.add(5);
        pq1.add(200);
        pq1.add(70);
        while(!pq1.isEmpty()){
            System.out.println(pq1.poll());
        }
    }
}
