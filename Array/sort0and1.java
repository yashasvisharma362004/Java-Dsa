public class sort0and1 {

    public static void swap(int arr,int left,int right){
         left = 0;
         right = arr.length-1;
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

    }

    public static void sort01(int arr[]){
        int left = 0;
        int right = arr.length-1;
        while(left < right){
            if(arr[left] == 1 && arr[right] == 0){
                swap(arr,left,right);
                left++;
                right--;
            }
            if(arr[left] == 0){
                left++;
            }
            if(arr[right] == 1){
                right--;
            }
        }
        printArray(arr);
    }
    public static void  printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
         int arr[] = {1,0,0,1,1,1,0,0};
         int n = arr.length;
    //     int zeroes = 0;
    //     for(int i=0;i<n;i++){
    //         if(arr[i] == 0){
    //             zeroes++;
    //         }
    //     }
    //     for(int i=0;i<n;i++){
    //         if(i<zeroes){
    //             arr[i] = 0;
    //         }
        
    //     else{
    //         arr[i] = 1;
    //     }
    // }
    // for(int i=0;i<n;i++){
    //     System.out.print(arr[i] + " ");
    // }
    sort01(arr);
    }   
}
