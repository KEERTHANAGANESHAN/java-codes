import java.util.*;

public class Main {
    public static int sumofDig(int n) {
        int sum = 0; 
        while(n>0) {
            int d=n%10;
            int r=d*d;
            sum+=r;
            n/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp=n;
        while(sumofDig(n)!=temp){
        if (sumofDig(n) == 1) {
            System.out.println("happy");
            return;
        } 
        n=sumofDig(n);
        }
            System.out.println("Not happy");
        }
    
}
