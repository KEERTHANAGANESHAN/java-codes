import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    String s=sc.nextLine();
	    int n=s.length();
	    int st=n;
	    for(int i=1;i<=n;i++){
	        for(int j=1;j<=st;j++){
	            if(i==1){
	            System.out.print(s.charAt(j-1)+" ");
	        }
	        else if(i==n){
	            System.out.print(s.charAt(n-j)+" ");
	        }
	        else if(j==1){
	            System.out.print(s.charAt(i-1)+" ");
	        }
	         else if(j==st){
	            System.out.print(s.charAt(n-i)+" ");
	        }
	        else{
	            System.out.print("  ");
	        }
	        }
		System.out.println();
	}
	}
}
