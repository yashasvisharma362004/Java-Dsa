public class sumofNaturalNumbers {
    public static int sumwithAlternatesign(int n){
        if(n == 0){
            return 0;
        }
        if(n%2 == 0){
            return sumwithAlternatesign(n-1) - n;
        }
        else{
            return sumwithAlternatesign(n-1) + n;
        }
    }
    public static void main(String[] args) {
        int n = 6;
        System.out.println(sumwithAlternatesign(n));
    }
}
