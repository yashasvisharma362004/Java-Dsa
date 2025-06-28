import java.util.*;
public class Doublell {

    class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public  Node head;
    public  Node tail;
    public static int size;

    // add at first
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    // add at last
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = null;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    // fun for printing list
    public void print(){
        if(head == null){
            System.out.println("ll is empty");
            return;
        }
        
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    // fun for removing first element
    public int removeFirst(){
        if(head == null){
            System.out.println("dll is empty");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;

        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }
    // fun for removing last element
    public void removeLast(){
        if(head == null){
            System.out.println("ll is empty");
        }
        if(size == 1){
            head = tail = null;
            size--;
            return;
        }
        tail = tail.prev;
        tail.next = null;
        size--;
    }
    public void reverse(){
         
    }
    public static void main(String args[]){
        Doublell ll = new Doublell();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);  
        //ll.print();
        //ll.removeFirst();
        ll.removeLast();
        ll.print();


    }
    
}
