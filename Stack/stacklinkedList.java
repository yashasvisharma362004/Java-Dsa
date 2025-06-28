//package Stack;

import java.util.ArrayList;
import java.util.*;

public class stacklinkedList {

   static  class StackB{
    static class Node{
        int data;
        Node next;
        Node(int data){//this is my constructor
            this.data = data;
            this.next = null;
        }
    }
    static class Stack{
        static Node head = null;
        // check linked list is empty or not
        public static boolean isEmpty(){
            return head == null;
        }
        //push
        public static void push(int data){
            //push ka mtlab h linkedList ke head ko replace kar dena
            //head ko hta ke dusra head leke aana
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;

        }
        //pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }
        //peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }
    }
    
    public static void main(String[] args){
        // implement stack using java collection framework
        Stack<Integer> s = new Stack<>(); 
        //Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()){
            System.out.println(s.peek);
            s.pop();
        }
    }
    }
}
