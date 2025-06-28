import java.util.*;
import java.util.LinkedList;
public class levelOrderTraversal {

    public static BFS(Node root){//iterative way
      Queue<Node>q = new LinkedList<>();

     if(root != null) q.add(root);
      while(q.size() > 0){
        Node temp = q.peek();
        if(temp.left != null) q.add(temp.left);
        if(temp.right != null) q.add(temp.right);
        System.out.println(temp.val + " ");
        q.remove();
      }
    }
    public static void main(String[] args) {
        //BFS using queue
        // we have to print 1 2 3 4 5 6 7 
        BFS(root);
    }
}
