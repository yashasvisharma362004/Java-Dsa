import java.util.*;
public class leftright {

    public static void partitionArray(int arr[],int index){
        if(index < 0 || index >= arr.length){
            System.out.println("Invalid index");
            return;
        }
        int pivot = arr[index];
        int result[] = new int[arr.length];
        int left = 0;
        int right = arr.length-1;

        for(int i=0;i<arr.length;i++){
            if(arr[i] <= pivot){
                result[left++] = arr[i];
            }
            else{
                result[right--] = arr[i];
                
            }
        }
        for(int i=0;i<arr.length;i++){
            arr[i] = result[i];
        }
    }
    public static void main(String args[]){
        int arr[] = {1,4,6,8,2,5};
        int index = 2;
    System.out.println(partitionArray(arr, index));
    //System.out.println(Arrays.toString(arr));
        
    }
}
