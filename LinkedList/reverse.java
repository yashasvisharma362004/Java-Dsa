//package LinkedList;
import java.util.*;

public class reverse {
    public static  class Node{
        int data;
        Node next;
        // constructur
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public  Node tail;
    public  Node next;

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
        temp.next =newNode;
    }

    // public void reverse(){ // O(n)
    //     Node prev = null;
    //     Node curr = head;
    //     tail = head; 
    //     Node next;

    //     // 3 var 4 steps yaad rakhna hai
    //     while(curr != null){
    //         next = curr.next;
    //         curr.next = prev;
    //         prev = curr;
    //         curr = next;
    //     }
    //     // yha par prev ko update kar do
    //     head = prev;

        
    // }

    public void print(){
        // if(head == null){
        //     System.out.println("ll is empty");
        // }
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
        //temp = temp.next;
    }

    // delete nthNode from end
    public void deleteNthfromEnd(int n){
        // cal size 
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }
        // corner case agar mujhe head ko hi delete karna hai
        if(n == sz){
            head = head.next;
            return;
        }
        // sz-n is my jo node mujhe delete karni h us se phele wali node
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while(i < iToFind){// this is my us node tak paunchne ka tarika 
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }
    /// check the ll ispalindrome or not
    /// slow fast approach 
        public Node findMid(Node head){
            Node slow = head;
            Node fast = head;

            while(fast != null && fast.next != null){
                slow = slow.next;//+1
                fast = fast.next.next; // +1

            }
            return slow;
        }

        // public boolean checkPalindrome(){
        //     if(head == null || head.next == null){
        //         return true;
        //     }
        //     // step 1-> find mid

        //     Node midNode = findMid(head);

        //     //step 2-> reverse left half
        //     Node prev = null;
        //     Node curr = midNode;
        //     Node next;
        //     while(curr != null){
        //         next = curr.next;
        //         curr.next = prev;
        //         prev = curr;
        //         curr = next;
        //     }

        //     Node right = prev;
        //     Node left = head; // right half ka head jab mera curr null ho jayega to prev jp hoga vo last node par hoga
        //     //step 3-> check left half is equal to right half
        //     while(right != null){
        //         if(left.data != right.data){
        //             return false;
        //         }
        //         left = left.next;
        //         right = right.next;
        //     }
        //     return true;
        // }

        public static boolean isCycle(){
            Node slow = head;
            Node fast = head;
            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;

                if( slow == fast){
                    return true;
                }
            }
            return false;// cycle doesnt exist
        }

        public static void removeCycle(){
            // detect cycle
            Node slow = head;
            Node fast = head;
            boolean cycle = false;
            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next;
                if(fast == slow){
                    // cycle present hai
                    cycle = true;
                    break;
                    // yha se m break kar jaunga kyuki mujhe cycle milte hi aage nhi jana
                }
            }
            if(cycle == false){
                return;
                // means cycle doesnt exist
            }

            //find meeting point
            slow = head;
            Node prev = null;//last node
            while(slow != fast){
                prev = fast;
                slow = slow.next;
                fast = fast.next.next;
            }

            //remove cycle -> last.next = null
            //prev.next = null;
        }

        public void zigZag(){
            // find mid
            Node slow = head;
            Node fast = head.next;
            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
            Node mid = slow;
            // reverse 2nd half
            Node curr = mid.next;
            mid.next = null;// maine do baag mein tod diya
            Node prev = null;
            Node next;
            while(curr != null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            Node left = head;
            Node right = prev;
            Node nextL ;
            Node nextR;
            // alternate merge
            while(left != null && right != null){
                nextL = left.next;
                left.next = right;
                nextR = right.next;
                right.next = nextL;

                left = nextL;
                right = nextR;
            }
        }
    public static void main(String args[]){
          LinkedList ll = new LinkedList();
          ll.addLast(1);
          ll.addLast(2);
          ll.addLast(2);
          ll.addLast(1);
         ll.addLast(5);

          //ll.deleteNthfromEnd(3);

          //ll.reverse();
        //   ll.print();

        //   System.out.println(ll.checkPalindrome());

        // head = new Node(1);
        // Node temp = new Node(2);
        // head.next = temp; 
        // head.next.next = new Node(3);
        // head.next.next.next = temp;

        //  System.out.println(isCycle());
        //  removeCycle();
        //  System.out.println(isCycle());
        ll.zigZag();
    }  
}
