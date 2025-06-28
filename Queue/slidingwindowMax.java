import java.util.*;
class slidingwindowMax{
    public static List<Integer> maxWindow(int arr[],int k){
        List<Integer>res = new ArrayList<>();
        
        for(int i=0;i<=arr.length-k;i++){//correct loop range
            int maxVal = Integer.MIN_VALUE;
            for(int j=i;j<i+k;j++){//include last element of window
                maxVal = Math.max(maxVal,arr[j]);
            }
            res.add(maxVal);
        }
        return res;

    }
    public static void main(String[] args) {
        int arr[] = {-1,3,-1,-3,5,3,6,7};
        int k =3;
        List<Integer> result = maxWindow(arr, k);
        System.out.println(result);
    }
}