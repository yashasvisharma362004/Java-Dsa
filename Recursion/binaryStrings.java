//package Recursion;

public class binaryStrings {

    public static void printBinStrings(int n,int lastPlace,String str){
        if(n == 0){
            System.out.println(str);
            return;
        }
        // kaam
        if(lastPlace == 0){
            printBinStrings(n-1, 0, str+"0");// agar 0 hai to 0 append kar skte h 1 bhi append kar skte h agle index ke liye 0 bhi likh do bech mein
            printBinStrings(n-1, 1, str+"1");
        }else{
            printBinStrings(n-1, 0, str+"0");
        }
    }
    public static void main(String args[]){
        printBinStrings(3, 0, "");
    }
}
