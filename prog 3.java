3. Display Prime Numbers in a Given Interval

import java.util.Scanner;

public class PrimeInterval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start of interval: ");
        int start = sc.nextInt();
        System.out.print("Enter end of interval: ");
        int end = sc.nextInt();

        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (i > 1) {
                boolean isPrime = true;
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) System.out.print(i + " ");
            }
        }
        sc.close();
    }
}