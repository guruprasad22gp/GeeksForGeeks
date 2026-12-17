package Graph_is_Tree_or_Not;

import java.util.ArrayList;

public class Solution1 {
	int edgeCount;

	public boolean isTree(int V, int[][] edges) {
		edgeCount = 0;
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}

		for (int[] x : edges) {
			int u = x[0];
			int v = x[1];
			adj.get(u).add(v);
			adj.get(v).add(u);
		}

		boolean[] visited = new boolean[V];
		for (int i = 0; i < V; i++) {
			if (!visited[i]) {
				if (DFS(i, adj, visited, -1)) {
					return false;
				}
			}
		}
		return edgeCount == V - 1;
	}

	private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int parent) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				edgeCount++;
				if (DFS(v, adj, visited, u)) {
					return true;
				}
			} else if (v != parent) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int V = 4;
		int[][] edges = { { 0, 1 }, { 0, 2 }, { 1, 2 }, { 2, 3 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isTree(V, edges));
	}
}