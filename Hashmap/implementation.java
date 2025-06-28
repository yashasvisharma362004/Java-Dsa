//package Hashmap;
import java.util.*;
public class implementation {
    public static void main(String args[]){
        //country(key),population(val)
        HashMap<String,Integer>map = new HashMap<>();
        //key and values insert karna padega
        //insertion
        map.put("India",120);
        map.put("US",30);
        map.put("China",150);
        System.out.println(map);
        //HashMaps are unordered jaruri nhi ki jo maine phele dala h vo phle hi print hoga
        map.put("China",180);//vo value update kar dega

        //Search
        if(map.containsKey("China")){
            System.out.println("key is present in the map");
        }else{
            System.out.println("key is not present in the map");
        }
        //key k sath vali value chaiye
        System.out.println(map.get("China"));//key exists
        System.out.println(map.get("Indonesia"));//key does not exist

        // int arr[] = {12,25,18};
        // for(int i=0;i<3;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // System.out.println();
        // for(int val:arr){
        //     System.out.print(val + " ");
        // }

        //for loop in HashMap
        //for(int val:arr)
        //starting mein jo likha h vo batayega ki meri value kya nikelegi
        for(Map.Entry<String,Integer>e:map.entrySet()){//maine apne map ko set mein convert kar diya hai
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
        //another method
        Set<String>keys = map.keySet();
        for(String key:keys){
            System.out.println(keys+" "+map.get(key));
        }
        map.remove("China");
        System.out.println(map);//remove fun se mera key aur value dono delete ho jati hai
    }
}
