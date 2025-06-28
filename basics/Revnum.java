// import java.util.*;
// public class Revnum {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         while(n>0){
//         int digit = n%10;
//         System.out.print(digit);
//         n = n/10;
    
//         }
//     }
// }

//reverse the orig number
import java.util.*;
public class Revnum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>0){
        int rev = 0;
        int lastDigit = n%10;
        n=n/10;
        rev = (rev*10)+lastDigit;
        System.out.print(rev);
    }
}
}


