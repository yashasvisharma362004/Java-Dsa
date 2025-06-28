import java.util.Stack;
public class nextGreatest {
    public static void main(String args[]){
        int[] arr = {6,8,0,1,3};
        int n = arr.length;
        Stack<Integer>s = new Stack<>();
        int nextGreater[] = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            //1.while treverse from rt to left jo elements chote h usko bahar kar do
            while(!s.isEmpty() && arr[s.peek()] < arr[i]){// arr[s.peek()] s.peek se merko index milega bahar m arr lga dunga to merko element mil jayega
                s.pop();
                //jab tak mere paas chote num aaye ja rahe h m un index ko kar dunga pop
            }
            //2.if else
            if(s.isEmpty()){
                nextGreater[i] = -1;
            }
            else{
                nextGreater[i] = arr[s.peek()];
            }

            //3.push in stack
            s.push(i);
        }
       
        for(int i=0;i<nextGreater.length;i++){
            System.out.println(nextGreater[i]);
        }
//time complexity isO(n)
//nextGreater in left loop ko aage se chla dena
//next smaller
    }
}
