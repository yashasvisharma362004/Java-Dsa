import java.util.*;

public class permutations {
    public static String beautifulStrings(int n){
        if( n == 1){
            return "1";
        }
       else if(n == 2){
            return "NO SOLUTION";
        }
        else if(n == 3){
            return "NO SOLUTION";
        }
        else if(n==4){
            return "2 4 1 3";
        }
        else{
            List<Integer>odd = new ArrayList<>();
            List<Integer>even = new ArrayList<>();
            //collect all odd numbers
            for(int i=1;i<=n;i+=2){
                odd.add(i);
            }
            //collect all even numbers
            for(int i=2;i<=n;i+=2){
                even.add(i);
            }
            //concatenate all odd and evn lists
            odd.addAll(even);
            //convert the list to a space separated
            StringBuilder result = new StringBuilder();
            for(int num : odd){
                result.append(num).append(" ");
            }
            return result.toString().trim();
            
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       String result = beautifulStrings(n);
       System.out.println(result);
    }
}
