import java.util.*;

public class Main {
    public static int sumofDiv(int n) {
        int sum = 1; 
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (sumofDiv(n) == m && sumofDiv(m) == n) {
            System.out.println("Amicable");
        } else {
            System.out.println("Not Amicable");
        }
    }
}
