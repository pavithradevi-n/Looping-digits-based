import java.util.*;
class EvenOddDifference {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int evenSum = 0, oddSum = 0;

            while (n > 0) {
                int d = n % 10;
                if (d % 2 == 0)
                    evenSum += d;
                else
                    oddSum += d;
                n /= 10;
            }
            System.out.println(evenSum - oddSum);
        }
    }
}
