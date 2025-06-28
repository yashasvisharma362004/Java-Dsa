//package Recursion;

public class xtothepowern {

    public static int power(int x,int n){
        if(n == 0){
            return 1;
        }
        int xnm1 = power(x,n-1);
        int xn = x*xnm1;
        return xn;
    }
    public static void main(String args[]){
        System.out.println(power(2,10));
    }
}
//time com O(n)
//customized code time com O(logn)

public static int optimizedPower(int a,int n){
    if(n == 0){
        return 1;
    }
    // time com o(n) abhi bhi
    // isko hum O(logn) kar skte hai
    int halfpower = optimizedPower(a, n/2);
    //int halfpowerSq = optimizedPower(a, n/2) * optimizedPower(a, n/2);
    int halfpowerSq = halfpower*halfpower;

    if(n%2 != 0){
        halfpowerSq = a* halfpowerSq;
    }
    return halfpowerSq;
}
