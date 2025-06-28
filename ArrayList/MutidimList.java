//package ArrayList;
import java.util.*;
public class MutidimList {
    public static void main(String args[]){
        ArrayList<ArrayList<Integer>>mainList = new ArrayList<>();
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);
        // main  list ke ander apni list ko add kar diya
        mainList.add(list);

        ArrayList<Integer>list2 = new ArrayList<>();
        list2.add(3);
        list2.add(4);
        mainList.add(list2);

        for(int i=0;i<mainList.size();i++){
            ArrayList<Integer>currList = mainList.get(i); // currlist ke ander store kar li vo list jo ith index ke upar store hai
            for(int j=0;j<currList.size();j++){
                System.out.println(currList.get(j) + " ");
            }
            System.out.println();
        }
        System.out.println(mainList);
    }
}
