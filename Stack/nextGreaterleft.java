import java.util.*;
public class nextGreaterleft {

    public static void highestinLeft(int arr[]){
        int n = arr.length;
        Stack<Integer>s = new Stack<>();
        int[] nextGreater = new int[n];
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]){
                s.pop();//chote wale elements ko bahar nikal do
            }

                if(s.isEmpty()){
                    nextGreater[i] = -1;//agar sare elements nikal diye aur mera stack empty ho gya 
                }
                else{
                    nextGreater[i] = arr[s.peek()];
                }
                s.push(i);
            }
            for(int i=0;i<n;i++){
                System.out.println(nextGreater[i] + " ");
            
        }
    }
    public static void main(String args[]){
        // phele hmne kiya h nextystem.out.println(Greater in right bas ek change es baar hum loop 0 se n chalayenge na ki peche se
        int arr[] = {1,5,2,4};
        highestinLeft(arr);
    }
    }

