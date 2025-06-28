public interface PreorderInorderPostorder {

    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public static void preorder(Node root){
        //preorder is root left right
        if(root == null){
            return;
        }
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);

    }
    public static void postoreder(Node root){
        if(root == null){
            return;
        }
        postoreder(root.left);
        postoreder(root.right);
        System.out.println(root.val);
    }

    public static void nthLevel(Node root,int n){
        if(root == null){
            return;
        }
        if(n == 1){
            System.out.print(root.val + " ");
        }
        //same as preOrder
        nthLevel(root.left, n-1);
        nthLevel(root.right, n-1);
    }

    public static int height(Node root){
        if(root == null || (root.left == null && root.right== null)) return 0;
        return 1 + Math.max(height(root.left),height(root.right));
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        Node f = new Node(7);
        b.left = e;
        b.right = f;

        //preorder(root);
       // inorder(root);
      // postoreder(root);
      //nthLevel(root, 2);

      // sare tree ko print karna chahata hu sare levels ko
      int level = height(root)+1;
      for(int i=1;i<=level;i++){
        nthLevel(root, i);
        System.out.println();//level order traversal
      }
    }
}
