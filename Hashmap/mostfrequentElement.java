import java.util.*;
class mostfrequentElement{

    public static void main(String args[]){
        int arr[] = {5,2,5,1,7,2,3,5,1,1};
        // in this question the most frequent element is 1 whose freq is 4
        int n = arr.length;
        Map<Integer,Integer>map = new HashMap<>();
        // my approach is find freq of all elements then make the hashmap of list and sort them in decending order and return 1 element
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);// har ek element ki freq aagyi
        }
        //convert the freqmap to a list of entries
        List<Map.Entry<Integer,Integer>>list = new ArrayList<>(map.entrySet());
        list.sort((a,b)-> b.getValue()-a.getValue());//sort it in descending order

        int res = list.get(0).getKey();
        System.out.println(res);
    }
}