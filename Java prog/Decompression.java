import java.util.*;

public class Decompression {

    public static String decode(String s) {

        Stack<Integer> numStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int num = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if (ch == '[') {
                numStack.push(num);
                strStack.push(current);

                current = new StringBuilder();
                num = 0;
            }

            else if (ch == ']') {

                int count = numStack.pop();
                StringBuilder temp = strStack.pop();

                for (int i = 0; i < count; i++) {
                    temp.append(current);
                }

                current = temp;
            }

            else {
                current.append(ch);
            }
        }

        return current.toString();
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter encoded string: ");
            String input = sc.nextLine();   // ✅ FIXED
            
            System.out.println("Decoded output: " + decode(input));
        }
    }
}