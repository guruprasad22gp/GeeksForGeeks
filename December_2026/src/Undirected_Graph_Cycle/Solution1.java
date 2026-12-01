package Undirected_Graph_Cycle;

import java.util.ArrayList;

public class Solution1 {
	public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		boolean[] visited = new boolean[n];

		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				if (DFS(i, -1, adj, visited)) {
					return true;
				}
			}
		}
		return false;
	}

	private boolean DFS(int source, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		visited[source] = true;

		for (int v : adj.get(source)) {
			if (!visited[v]) {
				if (DFS(v, source, adj, visited)) {
					return true;
				}
			} else if (parent != v) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int[][] adj = { { 1, 2 }, { 0, 2 }, { 0, 1, 3 }, { 2 } };

		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for (int[] row : adj) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			list.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isCycle(list));
	}
}