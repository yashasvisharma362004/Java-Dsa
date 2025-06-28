//package LinkedList;
import java.util.*;

public class searching {
    public class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node next;
// add a node at the end of the linkedList
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    // fun for printing linkedList
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static int itrSearch(int key){
        Node temp = head;
        int i=0;
        while(temp != null){
            if(temp.data == key ){
                return i;
            }
            temp = temp.next;
            i++;
        }
        // key not found
        return -1;
    }
    public static void main (String args[]){
        // linear search using iterative operation
        searching ll = new searching();
        ll.add(2);
        ll.add(1);
        ll.add(4);
        ll.add(5);
        ll.add(3);
        
        // for(int i=0;i<ll.size();i++){
        //     System.out.println(ll.get(i));
        // }

        ll.print();

        System.out.println(itrSearch(3));
        System.out.println(itrSearch(10));

    }
}
