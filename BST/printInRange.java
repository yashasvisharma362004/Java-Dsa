import java.util.*;
public class printInRange {

    public static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
    }

    public static void printpath(ArrayList<Integer>path){
        for(int i=0;i<path.size();i++){
            System.out.println(path.get(i));
        }
        System.out.println();
    }

    public static void printrootToleaf(Node root,ArrayList<Integer>path){
        if(root == null){
            return;
        }
        path.add(root.data);
        if(root.left == null && root.right == null){
            printpath(path);
        }
        printrootToleaf(root.left, path);
        printrootToleaf(root.right, path);
        path.remove(path.size()-1);
    }

    public static void printinRange(Node root,int k1,int k2){
        if(root == null){
            return;
        }
        if(root.data >= k1 && root.data <= k2){
            printinRange(root.left, k1, k2);
            System.out.println(root.data + " ");
            printinRange(root.right, k1, k2);
        }
        else if(root.data < k1){
            printinRange(root.left, k1, k2);
        }
        else{
            printinRange(root.right, k1, k2);
        }
    }

    public static Node insert(Node root,int val){
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(root.data > val){
            root.left = insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;
    }
    public static void main(String[] args) {
        int values[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for(int i=0;i<values.length;i++){
            root = insert(root, values[i]);
        }
        printinRange(root, 0,10);

        printrootToleaf(root, new ArrayList<>());
    }
}
