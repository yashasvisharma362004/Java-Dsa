public class linearSearch {
    public static void printAllIndices(int arr[],int target,int idx){
        //jha par target present h vo sare indices print karne hai
        //base case
        if(idx >= arr.length){
            return;
        }
        if(arr[idx] == target){//self work
            System.out.println(idx);
           
        }
        printAllIndices(arr, target, idx+1);//aage ke sare indices ke liye fun call kar diya
    }
    //linear search if x exists in array or not
    public static boolean linearsearch(int arr[],int target,int idx){
        //base case
        if(idx >= arr.length){//equal to n aur us se bahar
            return false;
        }
        if(arr[idx] == target){
            return true;
        }
        if(linearsearch(arr, target, idx+1)){
            return true;
        }
        return false;

    }
    public static void main(String[] args) {
        int arr[] = {1,2,10,7,10,110};
        int arr1[] = {10,10,30,10,50};
        int target = 10;  
        // if(linearsearch(arr1, target, 0)){
        //     System.out.println("Yes");
        // }
        // else{
        //     System.out.println("No");
        // }
        printAllIndices(arr1, target, 0);
        printAllIndices(arr, target, 0);

    }
}
