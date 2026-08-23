import java.util.Scanner;

public class Q9_NumberPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int reverse = 0;

        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }

        System.out.println(original == reverse
                ? original + " is a palindrome."
                : original + " is not a palindrome.");

        sc.close();
    }
}
