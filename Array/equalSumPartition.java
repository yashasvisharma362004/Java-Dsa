public class equalSumPartition {

    public static boolean partitionArray(int arr[]){
        int n = arr.length;
        int totalSum = 0;
        for(int i=0;i<n;i++){
            totalSum += arr[i];
        }
        int preSum = 0;
        for(int i=0;i<n-1;i++){
            preSum += arr[i];
            int suffSum = totalSum - preSum;
            if(preSum == suffSum){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {5,3,2,6,3,1};
        int n = arr.length;
        System.out.println(partitionArray(arr));

    }
}
