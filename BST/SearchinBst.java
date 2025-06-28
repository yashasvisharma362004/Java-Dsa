public class SearchinBst {
    public static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }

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
    public static boolean search(Node root,int key){//time com of search is O(H)
        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        if(root.data > key){
            // go to left subtree
           return search(root.left,key);//agar milti h true return kar dega varna false
        }
        else{
            return search(root.right,key);//same as above
        }

    }
    public static void main(String[] args) {
        int values[] = {8,5,3,6,1,4,10,11,14};
        Node root = null;

        for(int i=0;i<values.length;i++){
            root = insert(root, values[i]);
        }

        if(search(root,10)){
            System.out.println("found");
        }
        else{
            System.out.println("Not found");
        }

    }
}
