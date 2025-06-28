public class bubblesort {
    public static void main(String args[]){
        int arr[] = {1,7,3,5,10,6};
        int n = arr.length;
        for(int i=0;i<n-1;i++){//we use n-1 kyuki last wala to apne aap apni jagah p paunch gya    
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            }
            for(int i=0;i<n;i++){
                System.out.println(arr[i] + " ");
        }
    }
}
