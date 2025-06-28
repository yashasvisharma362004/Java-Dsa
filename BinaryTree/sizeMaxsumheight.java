public class sizeMaxsumheight {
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
        if(root == null){
            return;
        }
        System.out.print(root.val);
        System.out.println();
        preorder(root.left);
        preorder(root.right);
    }
    public static int size(Node root){
        if(root == null){
            return 0;
        }
        return 1 + size(root.left) + size(root.right);
    }
    public static int sum(Node root){
        if(root == null){
            return 0;
        }
        return root.val + sum(root.left) + sum(root.right);
    }
    public static int max(Node root){
        if(root == null)return Integer.MIN_VALUE;
        int a = root.val;
        int b = max(root.left);
        int c = max(root.right);
        return Math.max(a,Math.max(b,c));
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }
        // //leaf Node
        // if(root.left == null && root.right == null){
        //     return 0;
        // }
        return 1 + Math.max(height(root.left),height(root.right));
    }
    public static int min(Node root){
        if(root == null){
            return Integer.MAX_VALUE;
        }
        int a = root.val;
        int b = min(root.left);
        int c = min(root.right);
        return Math.min(a,Math.min(b,c));
    }
    public static int product(Node root){
        if(root == null){
            return 1;
        }
        return root.val*product(root.left)*product(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(11);
        Node a = new Node(2);
        root.left = a;
        Node b = new Node(3);
        root.right = b;
        Node c = new Node(400);
        a.left = c;
        Node d = new Node(5);
        a.right = d;
        Node e = new Node(6);
        b.right = e;
        preorder(root);
        System.out.print("size of tree is -> ");
        System.out.println(size(root));

        System.out.print("sum of tree is->");
        System.out.println(sum(root));
        System.out.println(max(root));
        System.out.println(height(root));
        System.out.println(min(root));
        System.out.println(product(root));
    }
}
