import java.util.*;


public class product {
    public static int Multiply(int a,int b){
        int prod = a*b;
        return prod;
    
}
public static void main(String args[]){
    int a;
    int b;
    Scanner sc = new Scanner(System.in);
     a = sc.nextInt();
     b = sc.nextInt();

    int result = Multiply(a,b);
    System.out.println(result);
}
}
