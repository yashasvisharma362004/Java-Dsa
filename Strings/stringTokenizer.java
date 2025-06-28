import java .util.*;
public class stringTokenizer {
    public static void main(String srga[]){
        // String name = "My name is yashasvi";
        // StringTokenizer st = new StringTokenizer(name);
        // while(st.hasMoreTokens()){
        //     System.out.println(st.nextToken());
        // }

        String str = "My,beta,is,varun";
        // StringTokenizer st = new StringTokenizer(str,",");
        // while(st.hasMoreTokens()){
        //     System.out.println(st.nextToken());
        // }

        String[] tokens = str.split(",");
        for(String token : tokens){
            System.out.println(token);
        }

    }
    
}
