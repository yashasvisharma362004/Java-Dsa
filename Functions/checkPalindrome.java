import java.util.*;
public class checkPalindrome {
    public static void main(String args[]){
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int orignum = n;
        int rev = 0;
        
        while(n!=0){
            int lastDigit = n%10;
            rev = rev*10+lastDigit;
            n=n/10;
        }
        if(rev == orignum){
            System.out.println("Number is palindrome");
        }
        else{
            System.out.println("Number is not palindrome");
        }

    }
}
