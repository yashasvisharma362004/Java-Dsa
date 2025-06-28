import java.util.*;
public record Deletion() {
    static class Node {
        int data;
        Node left, right;
    
        public Node(int value) {
            data = value;
            left = right = null;
        }
    }
    
    static class BST {
        Node root;
    
        // Insert a node into the BST
        public Node insert(Node root, int key) {
            if (root == null) return new Node(key);
    
            if (key < root.data)
                root.left = insert(root.left, key);
            else if (key > root.data)
                root.right = insert(root.right, key);
    
            return root;
        }
    
        // Find the minimum value node in the BST (Inorder Successor)
        public Node findMin(Node root) {
            while (root.left != null)
                root = root.left;
            return root;
        }
    
        // Delete a node from BST
        public Node deleteNode(Node root, int key) {
            if (root == null) return root;
    
            if (key < root.data) 
                root.left = deleteNode(root.left, key);
            else if (key > root.data) 
                root.right = deleteNode(root.right, key);
            else {
                // Case 1: Node with no children (leaf node)
                if (root.left == null && root.right == null) {
                    return null;
                }
                // Case 2: Node with one child
                else if (root.left == null) {
                    return root.right;
                }
                else if (root.right == null) {
                    return root.left;
                }
                // Case 3: Node with two children
                else {
                    Node temp = findMin(root.right); // Find inorder successor
                    root.data = temp.data;          // Copy successor's value
                    root.right = deleteNode(root.right, temp.data); // Delete successor
                }
            }
            return root;
        }
    
        // Inorder Traversal of BST (Left -> Root -> Right)
        public void inorder(Node root) {
            if (root == null) return;
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    
        public static void main(String[] args) {
            BST tree = new BST();
            tree.root = tree.insert(tree.root, 50);
            tree.root = tree.insert(tree.root, 30);
            tree.root = tree.insert(tree.root, 70);
            tree.root = tree.insert(tree.root, 20);
            tree.root = tree.insert(tree.root, 40);
            tree.root = tree.insert(tree.root, 60);
            tree.root = tree.insert(tree.root, 80);
    
            System.out.print("Inorder before deletion: ");
            tree.inorder(tree.root);
            System.out.println();
    
            int key = 50; // Node to delete
            System.out.println("Deleting node: " + key);
            tree.root = tree.deleteNode(tree.root, key);
    
            System.out.print("Inorder after deletion: ");
            tree.inorder(tree.root);
            System.out.println();
        }
    }
}