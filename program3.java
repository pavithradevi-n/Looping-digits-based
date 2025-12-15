import java.util.*;
class DigitOccurred {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int d = sc.nextInt();
            boolean found = false;

            while (n > 0) {
                if (n % 10 == d) {
                    found = true;
                    break;
                }
                n /= 10;
            }
            System.out.println(found);
        }
    }
}
