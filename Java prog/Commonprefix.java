import java.util.*;

class Commonprefix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            String arr[] = new String[n];
            
            for(int i = 0; i < n; i++) {
                arr[i] = sc.next();
            }
            
            String prefix = arr[0];
            
            for(int i = 1; i < n; i++) {
                
                while(arr[i].indexOf(prefix) != 0) {
                    prefix = prefix.substring(0, prefix.length() - 1);
                    
                    if(prefix.isEmpty()) {
                        System.out.println("");
                        return;
                    }
                }
            }
            
            System.out.println(prefix);
        }
    }
}