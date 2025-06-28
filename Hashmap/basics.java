import java.util.*;
class basics{
    public static void main(String args[]){
        Map<String,Integer>mp = new HashMap<>();
        //Adding elements to map
        mp.put("Akash",21);
        mp.put("Yash",16);
        mp.put("Lav",17);
        mp.put("Rishika",19);
        mp.put("Harry",18);

        //Getting value of a key in a HashMap
        System.out.println(mp.get("Yash"));//16
        System.out.println("rahul");//null

        //changing updating value of key in a HashMap
        mp.put("Akash",32);//Akash->25

        //remove a pair from HashMap
        System.out.println(mp.remove("Akash"));
        System.out.println(mp.remove("riya"));

        //checking a value in a the HashMap
        System.out.println(mp.containsKey("Yash"));
        System.out.println(mp.containsKey("Akash"));

        // Adding a new entry only if the new key doesn;t exist already
        if(!mp.containsKey(("Akash"))) mp.put("Akash",40);
        //or
        mp.putIfAbsent("Yashika", 30);

        //get all the keys in the HashMap
        System.out.println(mp.keySet());
        //get all the value in a HashMap
        System.out.println(mp.values());
        //get both key bhi aur value bhi
        System.out.println(mp.entrySet());
        
        //treverse all the entries of HashMap-multiple methods
        for(String key : mp.keySet()){
            System.out.printf("Age of %s is %d\n", key,mp.get(key));
        }System.out.println();

        // for(Map.Entry<String,Integer>e : mp.entrySet()){
        //     System.out.printf("Age of %s is %d\n" , e.getKey(),e.getValue());
        // }

        for(var e : mp.entrySet()){
            System.out.printf("Age of %s is %d\n" , e.getKey(),e.getValue());
        }


    }
}