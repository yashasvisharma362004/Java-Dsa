
public class revarray {

    public static void revArray(int arr[]){
        int n = arr.length;
        int s=0;
        int e=n-1;
        while(s<=e){
            int temp = arr[e];
            arr[e] = arr[s];
            arr[s] = temp;
            s++;
            e--;
        }
    }
 public static void main(String args[]){
   int arr[] = {1,2,3,4,5};
   int n = arr.length;
   revArray(arr);
   for(int i=0;i<n;i++){
    System.out.println(arr[i]);
   }
 }   
}
