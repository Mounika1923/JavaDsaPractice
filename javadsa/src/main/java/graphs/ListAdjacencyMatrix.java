package graphs;

import java.util.ArrayList;

class Pair {
	
	int node;
	int weight;
	
	Pair(int node ,int weight)
	{
		this.node =node;
		this.weight =weight;
	}
	
      @Override
	    public String toString() {
	        return "(" + node + "," + weight + ")";
	    }
}


public class ListAdjacencyMatrix {
	
	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> a = new ArrayList<>();
		
		int n=5 ,m=6;
		for(int i=0;i<=n;i++)
		{
			a.add(new ArrayList<Integer>());
		}
		
		a.get(1).add(2);
		a.get(1).add(3);
		a.get(3).add(1);
		a.get(3).add(4);
		a.get(2).add(1);
		a.get(2).add(4);
		a.get(2).add(5);
		a.get(4).add(3);
		a.get(4).add(2);
		a.get(4).add(5);


		 for(int i = 1; i <= n; i++) {
	            System.out.print("Node " + i + ": ");
	            for(int neighbor : a.get(i)) {
                System.out.print(neighbor + " ");
            }
	            System.out.println();
        }
		 
		System.out.println(a);
	}

}
