package Directed_Graph_Cycle;

import java.util.ArrayList;

public class Solution1 {
	public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		boolean[] visited = new boolean[n];
		boolean[] recursive = new boolean[n];
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				if (DFS(i, adj, visited, recursive)) {
					return true;
				}
			}
		}
		return false;
	}

	private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] recursive) {
		visited[u] = true;
		recursive[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				if (DFS(v, adj, visited, recursive)) {
					return true;
				}
			} else if (recursive[v]) {
				return true;
			}
		}

		recursive[u] = false;
		return false;
	}

	public static void main(String[] args) {
		int[][] arr = { { 1 }, { 2 }, { 0, 3 }, {} };

		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int[] row : arr) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			adj.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isCyclic(adj));
	}
}
