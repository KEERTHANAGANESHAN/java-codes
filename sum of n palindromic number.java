import java.util.*;
public class Main
{
    public static boolean isPalin(int n){
        int rev=0;
        int tem=n;
        while(n!=0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;
        }
        return(rev == tem);
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int sum=0;
	    int ct=0;
	    int num=1;
	    while(ct<n){
	        if(isPalin(num)){
	        sum+=num;
	        ct++;
	    }
	    num++;
	    }
		System.out.println(sum);
	}
}
