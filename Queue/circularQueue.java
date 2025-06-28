import java.util.*;

class CircularQueueA{
    int f = -1;
    int r = -1;
    int size = 0;
    int arr[] = new int[5];
    int n = arr.length;

   public void add(int x) throws Exception{
        if(size == 0){
            f = r = 0;
            arr[0] = x;
        }
        else if(size == n){
            //System.out.println("queue is full");
            //but m error dena chahta hu
            throw new Exception("Queue is Full"); 
        }
        else if(r < n-1){
            //basic condn h seedha add karta rahunga
            arr[++r] = x;
        }
        else if(r == n-1){
            r = 0;
            arr[0] = x;
        }
        size++;
    }
    public int remove()throws Exception{
        if(size==0){
            // System.out.println("queue is empty!");
            // return -1;
            throw new Exception("Queue is empty!");
        }
        else if(f == n-1){
            int val = arr[f];
            f = 0;
            return val;
        }
        else{
            // basic condn
            int val = arr[f];
            f++;
            size--;
            return val;
        }
    }
    public int peek() throws Exception{
        if(size == 0){
           throw new Exception("queue is empty!"); 
        }
        return arr[f];
    }
    public boolean isEmpty(){
        if(size == 0){
            return true;
        }
        else{
            return false;
        }
    }
    public void display(){
        if(size == 0){
        System.out.println("queue is empty!");
        return;
        }
        if(f <= r){
            for(int i=f;i<=r;i++){
                System.out.println(arr[i] + " ");
            }
        }
        else{
            // rear < f
            for(int i=f;i<n;i++){
                System.out.println(arr[i] + " ");
            }
            for(int i=0;i<=r;i++){
                System.out.println(arr[i] + " ");
            }
        }
        System.out.println();
    }
}
public class circularQueue {
    public static void main(String args[]) throws Exception{
        CircularQueueA q = new CircularQueueA();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);// 1 2 3 4
        q.display();
        q.remove();
        q.display();// 2 3 4
        q.add(5);
        q.display();
        q.add(6);
        q.display();// 6 2 3 4 5 but print to aise hi hoga na 2 3 4 5 6
        //q.add(7);//exception throw karega
        for(int i=0;i<q.arr.length;i++){
            System.out.print(q.arr[i] + " ");
        }
    }
}
