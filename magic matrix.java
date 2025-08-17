import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc =new Scanner(System.in);
	    int n=sc.nextInt();
	    int m=sc.nextInt();
	    int [][]arr=new int[n][m];
	    for(int i=0;i<n;i++){
	        for(int j=0;j<m;j++){
	            arr[i][j]=sc.nextInt();
	    }
	    }
	    
	    int msum=0;
	    for(int i=0;i<n;i++){
	        for(int j=0;j<m;j++){
	            if(i==j)msum+=arr[i][j];
	    }
	    }
	    int esum=0;
	    for(int i=0;i<n;i++){
	        for(int j=0;j<m;j++){
	            if(i+j==n-1)esum+=arr[i][j];
	    }
	    }
	    if(msum!=esum){
	        System.out.println(false);
	        return;
	    }
	    for(int i=0;i<n;i++){
	        int rsum=0;
	        for(int j=0;j<m;j++){
	            rsum+=arr[i][j];
	        }
	        if(rsum!=msum){
	             System.out.println(false);
	             return;
	        }
	        }
	        for(int i=0;i<n;i++){
	        int csum=0;
	        for(int j=0;j<m;j++){
	            csum+=arr[j][i];
	        }
	        if(csum!=msum){
	             System.out.println(false);
	             return;
	        }
	        }
	         System.out.println(true);
	    
	}
}