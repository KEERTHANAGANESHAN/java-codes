import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("enter vertex count:");
	    int vertices=sc.nextInt();
	    System.out.print("enter edge count:");
	    int edge=sc.nextInt();
	     List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < edge; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edge; i++) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            adj.get(from).add(to);
            adj.get(to).add(from); //undirected
        }
        
        for (int i = 0; i < edge-1; i++) {
            System.out.print(i + " → ");
            for (int neighbor : adj.get(i)) {
                System.out.print(neighbor+" ");
            }
            System.out.println();
        }
	}
}