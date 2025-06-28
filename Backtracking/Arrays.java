import java.util.List;

public class Arrays {

    public static void changeArr(int[] arr,int idx,int val){
            // base case
                if(idx == arr.length){
                    printArr(arr);
                    return;
                }
                //time and space complexity is O(n )
            //recursion
            arr[idx] = val;//upar upar jate jate
            changeArr(arr, idx+1, val+1);//recursion call
            arr[idx] = arr[idx]-2;//backtracking step
            //vapas aate time m har ek index se -2 kar dunga
    }
    public static void printArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[] = new int[5];
        changeArr(arr,0,1);
        //phele to meri array ko change kar du aur fer jo array aayegi usko m print karvau 
        printArr(arr);
    }
    public static void sort(char[] str1charArray) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sort'");
    }
    public static List<Integer> asList(int i, int j, int k, int l, int m, int n) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'asList'");
    }
}
