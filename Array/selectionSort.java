public class selectionSort {
    public static void main(String args[]){
        int arr[] ={1,2,3,4,5,6};
        int n = arr.length-1;
        //int minindex = i;
        for(int i=0;i<n;i++){
            int minindex = i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minindex]){
                    minindex = arr[j];

                }
            }
            if(arr[minindex] != i){
                int temp = arr[minindex];
                arr[minindex] = arr[i];
                arr[i] = temp;
            }
        }
            for(int i=0;i<n;i++){
                System.out.println(arr[i]);
            }
        }
    }

