import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("enter vertex count:");
	    int vertices=sc.nextInt();
	    System.out.print("enter edge count:");
	    int edge=sc.nextInt();
	    
	    int[][] graph=new int[vertices][vertices];
	    
	    for(int i=0;i<edge;i++){
	        int from=sc.nextInt();
	        int to=sc.nextInt();
	        
	        graph[from][to]=1;
	        graph[to][from]=1;
	    }
	    for(int i=0;i<vertices;i++){
	        for(int j=0;j<vertices;j++){
	            System.out.print(graph[i][j]+" ");
	        }
	        System.out.println();
	    }
	}
}
