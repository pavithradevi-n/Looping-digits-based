import java.util.*;
class LargestDigit {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int max = 0;

            while (n > 0) {
                int d = n % 10;
                if (d > max)
                    max = d;
                n /= 10;
            }
            System.out.println(max);
        }
    }
}
