import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            long n = scanner.nextLong();
            for (int k = 2; ; k++) {
                long divisor = (1L << k) - 1;
                if (n % divisor == 0) {
                    System.out.println(n / divisor);
                    break;
                }
            }
        }
        scanner.close();
    }
}