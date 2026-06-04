import java.util.*;

class nextpermutation {

    static void nextPermutation(char[] arr) {

        int i = arr.length - 2;

        // Find first decreasing element from right
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i >= 0) {

            int j = arr.length - 1;

            // Find just larger element
            while (arr[j] <= arr[i]) {
                j--;
            }

            // Swap
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        // Reverse remaining part
        int left = i + 1;
        int right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            
            char[] arr = s.toCharArray();
            
            nextPermutation(arr);
            
            System.out.println(new String(arr));
            sc.close();
        }
    }
}