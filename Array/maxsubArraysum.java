//package Array;

public class maxsubArraysum {
    public static void main(String args[]){
        int  arr[] = {1,2,3,4,5};
        int sum_array = 0;
        int total_sum = Integer.MIN_VALUE;
        int n = arr.length;
        for(int i=0;i<n;i++){
            sum_array = sum_array + arr[i];
            if(sum_array < 0){
                sum_array = 0;
            }
        total_sum = Math.max(sum_array,total_sum);
        }
        System.out.println("The max sum is:" + total_sum);
    }
}
