//package Recursion;

public class backtrackingarray {

    public static void changeArr(int arr[],int i,int val){
        // base case
        if(i == arr.length){
            printArray(arr);
            return;
        }
        //recursion
        arr[i] = val;// arr[i] 
        changeArr(arr,i+1,val+1);//fnx call
        arr[i] = arr[i] - 2;//backtracking step
    }

    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+ " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[] = new int[5];
        changeArr(arr,0,1);
        printArray(arr);
        //time complexity O(n)
        //call stack se vapas aate time kuch karna is my backtracking
    }
}
