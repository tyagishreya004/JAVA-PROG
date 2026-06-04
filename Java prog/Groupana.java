import java.util.*;

class   Groupana {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            sc.nextLine();
            
            String[] strs = new String[n];
            
            for (int i = 0; i < n; i++) {
                strs[i] = sc.nextLine();
            }
            
            HashMap<String, List<String>> map = new HashMap<>();
            
            for (String str : strs) {
                
                int[] freq = new int[26];
                
                for (char ch : str.toCharArray()) {
                    freq[ch - 'a']++;
                }
                
                String key = Arrays.toString(freq);
                
                if (!map.containsKey(key)) {
                    map.put(key, new ArrayList<>());
                }
                
                map.get(key).add(str);
            }
            
            for (List<String> group : map.values()) {
                System.out.println(group);
            }
        }
    }
}