import java.util.*;
class CountDigit {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int d = sc.nextInt();
            int count = 0;

            while (n > 0) {
                if (n % 10 == d)
                    count++;
                n /= 10;
            }
            System.out.println(count);
        }
    }
}
