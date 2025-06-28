public class kmultiplesofN {
    //time and space com of the code is O(k)
    public static void  print(int n,int k){
        //base case
        if(k == 1){
            System.out.println(n);
            return;
        }
        //recursion
        print(n,k-1);//k-1 tak recursion se mil jayega
        System.out.println(n*k);//self work
    }
    public static void main(String[] args) {
        int n = 5;
        int k = 4;
        print(n, k);
    }
}
