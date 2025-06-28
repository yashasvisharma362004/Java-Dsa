import java.util.*;
public class decitoBin {
    // divide by 2 when n > 0
    // find rem 
    // bin = bin + rem*10to the pow
    // pow++
    // n=n/2
    // bin se deci mein base 10 hoga deci to bin mein base 2 hoga

    public static int decitoBinNum(int n){
        int pow = 0;
        int binNum = 0;
        while(n > 0){
            int rem = n%2;
            binNum = binNum + (rem*(int)Math.pow(10,pow));
            pow++;
            n = n/2;
        }
        return binNum;
    }
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
        int result = decitoBinNum(n);
         System.out.println(result);


    }
}
