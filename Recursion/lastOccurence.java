//package Recursion;

public class lastOccurence {
    public static int LastOccurence(int arr[], int key, int i){
        // base case: if we reach end of array
        if(i == arr.length){
            return -1;
        }
    
        // check in the rest of the array first
        int isFound = lastOccurence(arr, key, i+1);
    
        // if found in rest of array, return that index
        if(isFound != -1){
            return isFound;
        }
    
        // otherwise, check current element
        if(arr[i] == key){
            return i;
        }
    
        // if not found at current index, and not ahead, return -1
        return -1;
    }
    
    
    public static int lastOccurence(int arr[],int key,int i){
        // look forward check with self
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccurence(arr, key, i+1);
        if(arr[i] == key && isFound == -1){
            return i;
        }
        return isFound;
    }
    public static void main(String args[]){
        int arr[] = {1,2,5,4,5,6,8,5,10};
        System.out.println(lastOccurence(arr, 5, 0));
    }
}
