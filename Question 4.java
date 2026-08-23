import java.util.Scanner;

public class Q4_PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean prime = n > 1;

        for (int i = 2; i <= Math.sqrt(n) && prime; i++) {
            if (n % i == 0)
                prime = false;
        }

        System.out.println(prime ? n + " is a prime number." : n + " is not a prime number.");
        sc.close();
    }
}
