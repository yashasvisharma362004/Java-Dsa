//package Recursion;

public class firstOccurence {

    // find the first occurenece of key
    public static int firstOccurence(int arr[],int key,int i){
        // time and space complexity O(n)
        // base case i represents my index
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }

        return firstOccurence(arr, key, i+1);
    }
    public static void main(String args[]){
        int arr[] = {8,5,4,3,7,4,10,15};
        System.out.println(firstOccurence(arr, 4 , 0));

    }
}
