 
 import java.util.*;
// public class Sum {
//     public static int printSum(){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = a+b;
//         return sum;
//     }
//     public static void main(String args[]){
//        int result = printSum();
//        System.out.println(result);
//     }
// }
// above code using parameters
import java.util.*;
public class Sum{
    public static int CalculateSum(int a,int b){
        int sum = a+b;
        return sum;
    }
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int result = CalculateSum(a, b);
    System.out.println(result);

}
}

