//package Array;

public class largest {

    public static int getLargest(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5,6};
        int n = arr.length;
        System.out.println("The largest number is :" + getLargest(arr));
    }
}
