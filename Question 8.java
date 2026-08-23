import java.util.Scanner;

public class Q8_Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int digits = String.valueOf(n).length();
        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            sum += (int) Math.pow(digit, digits);
            n /= 10;
        }

        System.out.println(sum == original
                ? original + " is an Armstrong number."
                : original + " is not an Armstrong number.");

        sc.close();
    }
}
