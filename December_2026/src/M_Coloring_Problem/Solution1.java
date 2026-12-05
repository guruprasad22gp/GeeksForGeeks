package M_Coloring_Problem;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
		int n = adj.size();
		int[] visited = new int[n];
		Arrays.fill(visited, -1);
		return solve(0, adj, n, m, visited);
	}

	private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int n, int m, int[] visited) {
		if (node == n) {
			return true;
		}

		for (int j = 0; j < m; j++) {
			if (isSafe(node, adj, j, visited)) {
				visited[node] = j;
				if (solve(node + 1, adj, n, m, visited)) {
					return true;
				}
				visited[node] = -1;
			}
		}

		return false;
	}

	private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int color, int[] visited) {
		for (int x : adj.get(node)) {
			if (color == visited[x]) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		int[][] arr = { { 1, 3, 2 }, { 0, 3 }, { 3, 0 }, { 1, 2, 0 } };
		int m = 3;

		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int[] row : arr) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			adj.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.graphColoring(adj, m));
	}
}