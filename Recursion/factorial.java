//package Recursion;

public class factorial {

    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        int fnm1 = fact(n-1);
        int fn = n*fact(n-1);
        return fn;
        // time and space complexity is O(n)
    }
    public static void main(String arga[]){
        int n = 5;
        System.out.println(fact(n));
    }
}
