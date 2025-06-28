// import java.util.*;
// public class targetindex {
//     public static int findindex(int[] a,int t){
//          int n = a.length;
//          int s=0;
//          int e = n-1;
         
//          while(s<=e){
//             int mid = s+(e-s)/2;
//             if(a[mid] == t)
//             return mid;
//             else if(a[mid] < t){
//                 s = mid + 1;
//             }
//             else{
//                 e = mid-1;
//             }
//          }
//          return -1;

//     }
//     public static void main(String[] args){
//         int[] a = {1,2,3,4,5,6,7,8,9};
//         int t = 3;
//         int index = findindex(a, t);
//         if(index != -1){
//             System.out.println("the lement is present at index " + index);
//         }
//         else{
//             System.out.println("Element is not present in array");
//         }

//     }
// }


import java.util.*;
public class targetindex{
    public static void main(String[] args){
        int a[] = {1,2,3,4,5,6,7,8};
        int target = 5;
        int n = a.length;
        for(int i=0;i<n;i++){
            if(a[i] == target){
                System.out.println("index of element is : "+ i);
                break;
            }
        }
        
    }
}