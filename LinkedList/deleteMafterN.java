import java.util.*;
public class deleteMafterN {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static void deleteNode(Node head,int m,int n){
        if (head == null || head.next == null){
            return;
        }
        Node curr = head;
        // retail m nodes
        while(curr != null){
            for(int i=1;i<m && curr != null;i++){
                curr = curr.next;
            }
            if(curr == null){
                break;
            }
        // delete n nodes
        Node temp = curr.next;
            for(int i=0; i<n && temp != null;i++){
                temp = temp.next;
            }
            curr.next = temp; // join the m node to th m+n+1 th node
                curr = temp;
    }

    }
    public static void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

    }
    public static void print(){
        if(head == null){
            System.out.println("ll is empty");
            return;
        }
        Node curr = head;
        while(curr != null){
            System.out.println (curr.data + "->");
            curr = curr.next;
        }

    }
    public static void main(String args[]){
        deleteMafterN ll = new deleteMafterN();
        int m = 2;
        int n = 2;
        ll.addFirst(8);
        ll.addFirst(7);
        ll.addFirst(6);
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.deleteNode(head, m, n);
        ll.print();
    }
}
