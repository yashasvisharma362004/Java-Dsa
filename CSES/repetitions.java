import java.util.*;
public interface repetitions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().trim();
        int n = str.length();
        int maxCount = 1;
        int count = 1;
        if(str.isEmpty()){
            System.out.println(0);
            return;
        }
        for(int i=1;i<n;i++){
            char ch = str.charAt(i);
            if(ch == str.charAt(i-1)){
            count++;
            maxCount = Math.max(count,maxCount);
            }
            else{
                count = 1;//reset the count when sequence breaks;
            }
        }
        System.out.println(maxCount);
    }
}
