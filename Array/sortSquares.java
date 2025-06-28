public class sortSquares {

    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void reverse(int ans[]){
        int n = ans.length;
        for(int i=n-1;i>=0;i--){
            System.out.print(ans[i] + " ");
        }
    }

    public static int[] sortSquares(int arr[]){
        int n = arr.length;
        int left = 0;
        int right = n-1;
        int k = 0;
        int ans[] = new int[n];
        while(left <= right){
            if(Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k++] = arr[left]*arr[left];
                left++;
            }
            else{
                ans[k++] = arr[right]*arr[right];
                right--;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {-10,-3,2,1,4,5};
       int sortedAquares[] = sortSquares(arr);
        reverse(sortedAquares);
        //printArray(sortedAquares);
    }
    
}
