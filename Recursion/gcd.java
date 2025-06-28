import java.util.*;
public class gcd {

    public static int bruteforceGCD(int x,int y){
        //brute force jo mera gcd hoga vo x or y mein se jo min h us tak ho skta h
        int min = Math.min(x,y);
        for(int i=min;i>=0;i--){
            if(x%i==0 && y%i==0){
                return i;
            }
        }
        return 1;
    }

    public static int Approach2(int x,int y){
        while(x%y != 0){
            int rem = x%y;
            x = y;
            y = rem;
        }
        return y;
        //time com is O(log min(x,y)) and space is O(1)
    }
    public static int bestApproach(int x,int y){
        if(y == 0){
            return x;
        }
        return bestApproach(y,x%y);
        //the time and space com of the code is O(logmin(x,y))
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x :");
        int x = sc.nextInt();
        System.out.println("Enter the value of y :");
        int y = sc.nextInt();

       // System.out.println(bruteforceGCD(x,y));
       //System.out.println(Approach2(x, y));
       System.out.println(bestApproach(x, y));
    }
}
