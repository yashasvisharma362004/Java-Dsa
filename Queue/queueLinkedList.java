class Node{
    int val;
    Node next;

    Node(int val){
        this.val = val;
    }
}

class QueueLL{
    Node head = null;
    Node tail = null;
    int size = 0;

    public void add(int x){
        Node temp = new Node(x);
        if(size == 0){
            head = tail = temp;
        }
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    public int peek(){
        if(size == 0){
            System.out.println("queue is empty");
            return -1;
        }
        return head.val;
    }

    public int remove(){
        if(size == 0){
            System.out.println("queue is empty");
            return -1;
        }
        int x = head.val;
        head = head.next;
        size--;
        return x;
    }
    public void display(){
        if(size == 0){
            System.out.println("queue is empty");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.println(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public boolean isEmpty(){
        if(size == 0){
            return true;
        }
        else{
            return false;
        }
    }
}
public class queueLinkedList {
    public static void main(String args[]){
        QueueLL l = new QueueLL();
        System.out.println(l.isEmpty());
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        l.add(50);
        //l.display();
        System.out.println(l.peek());
        l.remove();
        System.out.println(l.isEmpty());
        l.display();
    }
}
