//package HashSet;
import java.util.*;
public class implimentation {
    public static void main(String[] args) {
        HashSet<String>st = new HashSet<>();
        st.add("James");
        st.add("Varun");
        st.add("Preeti");
        st.add("Yashu");
        System.out.println(st);
        System.out.println(st.contains("James"));
        st.remove("James");
        System.out.println(st);
        for(String s : st){
            System.out.println(s);
        }
        System.out.println(st.size());
    }
}
