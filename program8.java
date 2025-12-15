import java.util.*;
class DigitFrequency {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            for (int i = 0; i <= 9; i++) {
                int temp = n, count = 0;
                while (temp > 0) {
                    if (temp % 10 == i)
                        count++;
                    temp /= 10;
                }
                if (count > 0)
                    System.out.println(i + " : " + count);
            }
        }
    }
}
