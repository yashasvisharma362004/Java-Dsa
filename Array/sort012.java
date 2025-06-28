public class sort012 {

    //public static void swap(int arr[],int i,int j){
    //     int temp = arr[i];
    //     arr[i] = arr[j];
    //     arr[j] = temp;
    // }

    // public static void sort(int arr[]){
    //     int n = arr.length;
    //     int low = 0;
    //     int mid = 0;
    //     int high = n-1;
    //     while(mid <= high){
    //         if(arr[mid] == 0){
    //             swap(arr,low,mid);
    //             low++;
    //             mid++;
    //         }
    //         else if(arr[mid] == 1){
    //             mid++;
    //         }
    //         else{
    //             swap(arr,mid,high);
    //             mid++;
    //             high--;
    //         }
    //     }

    // }

    public static void sortColors(int arr[]){
            int count0 = 0;
            int count1 = 0;
            int count2 = 0;

            for(int num : arr){
                if(num == 0) count0++;
                else if(num == 1) count1++;
                else if(num == 2) count2++;

            }
            int idx = 0;
            while(count0-- > 0){
                arr[idx] = 0;
                idx++;
            }
            while(count1-- > 0){
                arr[idx] = 1;
                idx++;
            }
            while(count2-- > 0){
                arr[idx] = 2;
                idx++;
            }
    }
    public static void main(String args[]){
        // there are two methods to solving this question
        // M1 by using binary approat
        // M2 by using count 0 1 and 2
        int arr[] = {1,2,0,0,1,2,2,1,1};
        int n = arr.length;
        //sort(arr);

        // Method 2
        sortColors(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
