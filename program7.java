import java.util.*;
class SwapFirstLast {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int temp = n, pow = 1;

            while (temp >= 10) {
                temp /= 10;
                pow *= 10;
            }

            int first = temp;
            int last = n % 10;
            int middle = (n % pow) / 10;

            int result = last * pow + middle * 10 + first;
            System.out.println(result);
        }
    }
}
