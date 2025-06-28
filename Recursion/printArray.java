class printArray{
    public static int printSum(int arr[],int idx){
            //1 index se last tak ka sum rec se nikal lunga 1st wala element baad mein add kar dunga
            if(idx == arr.length-1){
                return arr[idx];
            }
            int n = arr.length; 
            if(idx == n){
                //empty array
                return 0;
            }
            int smallAns = printSum(arr, idx+1);
            return arr[idx] + smallAns;
    }
    public static int printMax(int arr[],int idx){
        if(idx == arr.length-1){//single length ka arrya aa jaye
            return arr[idx];
        }
        int curr = arr[idx];
        //int max = Math.max(curr,printMax(arr, 1));
        int smallAns = printMax(arr, idx+1);
        return Math.max(curr,smallAns);//means curr aur is mein se jo max h vo return karna hai
    }
    public static void print(int arr[],int idx){
        //5 ko m khud print karva dunga baki kaam recursion kar dega
        int n = arr.length;
        if(idx==n){
            return;
        }
        System.out.println(arr[idx]);
        print(arr,idx+1);
    }
    public static void main(String[] args) {
        int arr[] = {5,4,3,2,1};
        int arr1[] = {5,6,8,3,7};
        
        //print(arr, 0);
       System.out.println( printMax(arr1, 0));
        System.out.println(printMax(arr, 0));
        System.out.println(printSum(arr1, 0));
        System.out.println(printSum(arr, 0));

    }
}