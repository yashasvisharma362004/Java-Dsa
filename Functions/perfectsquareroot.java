import java.util.*;
public class perfectsquareroot {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int s = 0;
        int e = n;
        while(s <= e){
        int mid = s+(e-s)/2;
        if(mid*mid == n){
            System.out.println(mid);
            break;
        }
        else if(mid*mid >n){
            e = mid-1;
        }
        else{
           s = mid+1;
        }
        }

    }
}
