package graphs;

import java.util.Arrays;

public class AdjacencyMatrix {
	
	public static void main(String[] args) {
		int n=5;
		int m =6;
		
		int[][]  a = new int[n+1][n+1];
		a[1][2]=1;
		a[2][1]=1;
		
		a[2][3]=1;
		a[3][2]=1;
		
		a[4][3]=1;
		a[3][4]=1;
        System.out.println(Arrays.deepToString(a));
	}

}
