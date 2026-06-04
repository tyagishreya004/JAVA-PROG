import java.util.*;

class Uniquech {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
            
            int freq[] = new int[256];
            
            for (int i = 0; i < str.length(); i++) {
                freq[str.charAt(i)]++;
            }
            
            char ans = '#';
            
            for (int i = 0; i < str.length(); i++) {
                if (freq[str.charAt(i)] == 1) {
                    ans = str.charAt(i);
                    break;
                }
            }
            
            if (ans == '#')
                System.out.println("-1");
            else
                System.out.println(ans);
        }
    }
}
