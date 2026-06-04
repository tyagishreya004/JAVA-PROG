import java.util.*;

class removedup{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
            
            boolean[] visited = new boolean[256];
            StringBuilder ans = new StringBuilder();
            
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                
                if (!visited[ch]) {
                    visited[ch] = true;
                    ans.append(ch);
                }
            }
            
            System.out.println(ans);
        }
    }
}