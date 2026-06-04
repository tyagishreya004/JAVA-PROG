import java.util.*;

class chechana{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            
            if (s1.length() != s2.length()) {
                System.out.println("Not Anagram");
                return;
            }
            
            int[] freq = new int[26];
            
            for (int i = 0; i < s1.length(); i++) {
                freq[s1.charAt(i) - 'a']++;
                freq[s2.charAt(i) - 'a']--;
            }
            
            for (int x : freq) {
                if (x != 0) {
                    System.out.println("Not Anagram");
                    return;
                }
            }
            
            System.out.println("Anagram");
        }
    }
}
