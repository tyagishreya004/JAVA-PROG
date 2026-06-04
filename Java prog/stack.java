import java.util.*;

class Stack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char[] arr = s.toCharArray();

        int n = arr.length;

        // manual stack
        char[] stack = new char[n];
        int top = -1;

        String result = "";

        for (int i = 0; i < n; i++) {

            if (arr[i] != ' ') {
                // PUSH
                stack[++top] = arr[i];
            } 
            else {
                // POP all for one word
                while (top != -1) {
                    result += stack[top--];
                }
                result += " ";
            }
        }

        // last word POP
        while (top != -1) {
            result += stack[top--];
        }

        System.out.println(result);
    }
}
