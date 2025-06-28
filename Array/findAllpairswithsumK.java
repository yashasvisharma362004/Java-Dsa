public class findAllpairswithsumK {
    public static int getPairsCount(int arr[],int k){
        int left = 0;
        int n = arr.length;
        int right = n-1;
        int count = 0;
        while(left < right){
            int sum = arr[left] + arr[right];
            if(sum == k){
               count++;
               left++;
               right--; 
            }
            else if(sum < k){
                left++;
            }
            else{
                right--;
            }
        }
        return count;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int arr1[] = {2,4,6,8,10};
        int k = 10;
        System.out.println(getPairsCount(arr1, k));
    }
}
