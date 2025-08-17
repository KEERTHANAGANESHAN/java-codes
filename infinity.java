import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int st=n;
	    int sp=0;
	    for(int i=1;i<=n;i++){
	        for(int j=1;j<=st;j++){
	            if(j==1||j==st || i+j==n+1||i==j){
	            System.out.print("*");
	            }
	            else{
	             System.out.print(" ");   
	            }
	        }
		System.out.println();
		}
	    
	}
}
