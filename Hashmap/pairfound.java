import java.util.*;
public class pairfound {

    public static void findPair(List<Integer> list, int k) {
        Map<Integer, Integer> map = new HashMap<>(); // Stores number and its index

        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            int complement = k - num; // The required pair value

            // Check if complement is already in the map
            if (map.containsKey(complement)) {
                System.out.println("Pair found: (" + complement + ", " + num + ")");
                return;
            }

            // Store the number and its index in the map
            map.put(num, i);
        }

        System.out.println("No pair found.");
    }
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 4, 6, 8, 3, 5);
        int k = 10;

        findPair(list, k);
    }
}
