import java.util.*;
public class factorial{
    public static int fact(int n){
        int f=1;
        if(n==0 || n==1)
        return 1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    public static void main(String args[]){
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int result = fact(n);
        System.out.println(result);
    }
}