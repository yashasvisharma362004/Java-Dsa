public class basics {

    public static class Node{
        int val;//by default 0
        Node right;//null
        Node left;//null

        public Node(int val){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public static void display(Node root){
        if(root == null){
            return;
        }
        //null.val merko null pointer exception de dega
        System.out.print(root.val+" -> ");
       if(root.left != null) System.out.print(root.left.val+"  ");
       if(root.right != null) System.out.print(root.right.val);
       System.out.println();
        display(root.left);//recursion
        display(root.right);

    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        root.left = a;
        Node b = new Node(3);
        root.right = b;
        Node c = new Node(4); 
        a.left = c;
        Node d = new Node(5);
        a.right = d;
        Node e = new Node(6); 
        b.right = e; 
        display(root);
        //ye print ho rha h preorder
    }
}
