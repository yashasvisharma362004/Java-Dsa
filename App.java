// public class App {
//     public static void main(String args[]){
//         System.out.println("Hello World");
//     }
// }
// public class App{
//     public static void main(String args[]){
//         int a = 15;
//         int b = 10;
//         int sum = a+b;
//         int diff = a-b;
//         System.out.println(sum);
//         System.out.println(diff);
//     }
// }

//Input
// import java.util.*;
// public class App{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//        // String name = sc.next();// when we use next fun means ek word hi aayega
//         String name = sc.nextLine();
//         //nextInt() used to take integer input
//         //nextFloat() float type input lene ke liye
//         System.out.println(name);

//     }
// }

// print sum of two numbers taking input from user
// import java.util.*;
// public class App{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = a+b;
//         System.out.println(sum);
        
//     }
// }

//Print number from 1 to 10 using while loop
// public class App{
//     public static void main(String args[]){
//         int i=1;
//         while(i<=10){
//             System.out.println(i);
//             i++;
//         }
//     }
// }

//print numbers from 1 to n taking input from user
import java.util.*;
public class App{
    public static void main(String srgs[]){
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int i=1;
        int sum = 0;
        while(i<=n){
            sum = sum + i;
           // System.out.println(i);
            i++;
        }
        System.out.println("sum is :" + sum);
        sc.close();
    }
}