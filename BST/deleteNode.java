public class deleteNode {

    public static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
    }
    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    public static Node delete(Node root,int val){
        if(root.data > val){
            //left mein search karna padega
           root.left = delete(root.left, val);
        }
        else if(root.data < val){
            //right sub mein jayenge
           root.right = delete(root.right, val);
        }
        else{
            //case in which root.data == val
            //jab hme hmari node mil gyi h

            //case 1: leaf Node
            if(root.left == null && root.right == null){
                return null;
            }
            //case 2: single child
            if(root.left == null){
                //means root ka right not null h
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }

            //case 3: two childer
            // in this we have to find inorder successor
            //IS is my left most node in right subtree
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
           root.right = delete(root.right,IS.data);//right ke ander jake IS vali Node ko kar diya delete
        }
        return root;
    }

    public static Node findInorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }
    public static Node insert(Node root,int val){
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(root.data > val){
            //left subtree
         root.left = insert(root.left,val);
        
        }
        else{
            //right subtree
            root.right = insert(root.right,val);
        }
        return root;
    }
    public static void main(String[] args) {
        int values[] = {8,5,3,6,1,4,10,11,14};
        Node root = null;

        for(int i=0;i<values.length;i++){
            root = insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

       root =  delete(root, 10);

       inorder(root);

    }
}
