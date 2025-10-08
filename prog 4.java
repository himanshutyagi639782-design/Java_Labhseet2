4. Check Neon Number

import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int square = num * num;
        int sum = 0;
        while (square != 0) {
            sum += square % 10;
            square /= 10;
        }

        System.out.println(num + (sum == num ? " is a Neon number." : " is not a Neon number."));
        sc.close();
    }
}
