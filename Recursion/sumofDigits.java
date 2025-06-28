public class sumofDigits {
    public static int countDigits(int n){
        n = Math.abs(n);
        if(n < 10){
            return 1;
        }
        return  1+ countDigits(n/10);
    }
    public static int sumofDigits(int n){
        //base case
        //if mera number agar 1 digit h to vhi mera ans h sum cal karne ki jarurat nhi h
        if(n >= 0 && n <= 9){
            return n;
        }
        //this is my recursion 
        int smallAns = sumofDigits(n/10);//sum of n-1 terms 
        return smallAns + n%10;//self work
    }
    public static void main(String[] args) {
        int n = 513;
        System.out.println(sumofDigits(n));
        System.out.println(countDigits(n));
    }
}
