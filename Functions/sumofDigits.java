import java.util.*;
public class sumofDigits {
    public static void main(String args[]){
        int sumofDigit = 0;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>0){
        int lastDigit = n%10;
        sumofDigit = sumofDigit + lastDigit;
        n = n/10;
        }
        System.out.println(sumofDigit);

    }
}
