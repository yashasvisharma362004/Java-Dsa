// import java.util.*;
// public class firstnonRepeatingchar {
//     public static void main(String[] args) {
//         String str = "abcabefge";
//         HashMap<String,Integer>map = new HashMap<>();
//         for(char ch : str.toCharArray()){
            
//         }
//     }
// }


public class FirstNonRepeatingCharacter {
    public static char findFirstNonRepeatingChar(String s) {
        int[] freq = new int[256]; // Array to store character frequencies

        // Step 1: Count the frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch]++; // Increment count for each character
        }

        // Step 2: Find the first character with frequency 1
        for (char ch : s.toCharArray()) {
            if (freq[ch] == 1) {
                return ch;
            }
        }

        return '\0'; // Return null character if no non-repeating character is found
    }

    public static void main(String[] args) {
        String str = "swiss";
        char result = findFirstNonRepeatingChar(str);

        if (result != '\0') {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
    }
}
