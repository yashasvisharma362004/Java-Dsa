public class printIncorDec {
    public static void printInc(int n){
        if(n == 1){
            System.out.println("1");
            return;
        }
        printInc(n-1);
        System.out.println(n);
    }
    public static void printDec(int n){
        if(n == 1){
            System.out.println("1");
            return;//base case
        }
        System.out.println(n);//self work
        printDec(n-1);//recursion
    }
    public static void main(String[] args) {
        int n = 5;
        printInc(n);
        System.out.println();
        printDec(n);
    }
}
