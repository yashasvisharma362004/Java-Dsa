//package Recursion;

public class nthfibonacci {

    public static int fibo(int n){
        // always write base case
        if(n == 0 || n == 1){
            return n;
        }
        int fibnm1 = fibo(n-1);
        int fibnm2 = fibo(n-2);
        int fibn = fibnm1 + fibnm2;
        return fibn;
    }
    public static void main(String args[]){
        int n = 10;
        System.out.println(fibo(n));
        //the time com of the code is O(2n)
        //the space com is O(n)
    }
}
