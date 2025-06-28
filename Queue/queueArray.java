import java.util.*;
 class queueA{
    //class bna k implement karna padega
    int f = -1;
    int r = -1;
    int size = 0;
    int arr[] = new int[100];
    //ab m bnauga fun
    public  void push(int val){
        if(r == arr.length-1){
            System.out.println("queue is full");
            return;
        }
        if(f == -1){//currently empty
            f = r = 0;
            arr[0] = val;
        }
        else{
            arr[r+1] = val;
            r++;
        }
        size++;
    }
    public int pop(){
        //front ko karte h hum pop
        if(size == 0){
            System.out.println("queue is empty nothing to remove");
            return -1;
        }
        int x = arr[f];
        f++;
        size--;
        return x;
        
    }
    public int peek(){
        if(size == 0){
            System.out.println("queue is empty");
            return -1;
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
            System.out.println("queue is empty");
        }
        else{
            for(int i=f;i<=r;i++){
                System.out.print(arr[i] + " ");
            }
        }
    }
}
public class queueArray {
    public static void main(String srgs[]){
        queueA q = new queueA();
        System.out.println(q.isEmpty());
        q.push(1);
        q.push(2);
        q.push(3);
        q.push(4);
        q.push(5);
        q.display();
        System.out.println();
        System.out.println(q.peek());
        q.pop();
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.size);
    }
}
