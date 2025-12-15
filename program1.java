import java.util.*;
class FirstDigit {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            n = Math.abs(n);
            while (n >= 10) {
                n /= 10;
            }
            System.out.println(n);
        }
    }
}
