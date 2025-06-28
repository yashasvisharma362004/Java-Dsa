import java.security.Key;

public class traversell {
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public static void main(String args[]){
        traversell ll = new traversell();
        int target = 15;
        Node n1 = ll. new Node(31);
        Node n2 = ll. new Node(21);
        Node n3 = ll.new Node(15);
        Node n4 = ll.new Node(7);
        Node n5 = ll.new Node(10);

        // link the nodes to form linked list
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        Node head = n1;
        Node curr = head;
        boolean found = false;
       while (curr != null) {
            if (curr.data == target) {
                found = true;
                if (curr.next != null) {
                    System.out.println(curr.next.data); // Print next node's data
                } else {
                    System.out.println(-1); // Target is the last node
                }
                break; // Exit loop once target is found
            }
            curr = curr.next; // Move to the next node
        }

        if (!found) {
            System.out.println("Target is not found in the list");
        }
    }
}
