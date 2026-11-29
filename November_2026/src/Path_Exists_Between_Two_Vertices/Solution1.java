package Path_Exists_Between_Two_Vertices;

import java.util.ArrayList;

public class Solution1 {
	public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
		int n = adj.size();
		boolean[] visited = new boolean[n];
		DFS(u, adj, visited);
		return visited[u] & visited[v];
	}

	private void DFS(int source, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		visited[source] = true;
		for (int x : adj.get(source)) {
			if (!visited[x]) {
				DFS(x, adj, visited);
			}
		}
	}

	public static void main(String[] args) {
		int u = 1;
		int v = 5;

		int[][] adj = { { 2, 3 }, { 2 }, { 0, 1 }, { 0 }, { 5 }, { 4 } };

		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for (int[] row : adj) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			list.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.checkPath(list, u, v));
	}
}
