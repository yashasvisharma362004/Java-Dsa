//package BitManipulation;

public class oddEven {

    public static void oddEvenNumber(int n){
        int bitMask = 1;
            if((n & bitMask) == 0){
                System.out.println("Even Number");
            }
            else{
                System.out.println("odd Number");
            }
    }
    public static int getIthBit(int n,int i){
        int bitMask = 1<<i;
        if((n & bitMask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }
    public static int setIthBit(int n,int i){
        int bitMask = (1<<i);
        return n | bitMask;
    }
    public static void main(String[] args) {
        // oddEvenNumber(3);
        // oddEvenNumber(5);
        // oddEvenNumber(14);
        getIthBit(10,2);
        setIthBit(10, 2);
    }
}
