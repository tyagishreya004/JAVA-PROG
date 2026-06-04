import java.util.*;

class validparanthesis {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) { 
            String s = sc.nextLine();
            
            char[] stack = new char[s.length()];
            int top = -1;
            
            boolean valid = true;
            
            for (char ch : s.toCharArray()) {
                
                if (ch == '(' || ch == '{' || ch == '[') {
                    stack[++top] = ch;
                } else {
                    
                    if (top == -1) {
                        valid = false;
                        break;
                    }
                    
                    char open = stack[top--];
                    
                    if ((ch == ')' && open != '(') ||
                            (ch == '}' && open != '{') ||
                            (ch == ']' && open != '[')) {
                        valid = false;
                        break;
                    }
                }
            }
            
            if (valid && top == -1)
                System.out.println("Valid");
            else
                System.out.println("Invalid");
        }
        }
    }
