package Bipartite_Graph;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		int[] visited = new int[n];
		Arrays.fill(visited, -1);

		for (int i = 0; i < n; i++) {
			if (visited[i] == -1) {
				if (!DFS(i, adj, visited, 0)) {
					return false;
				}
			}
		}

		return true;
	}

	private boolean DFS(int currNode, ArrayList<ArrayList<Integer>> adj, int[] colors, int currColor) {
		colors[currNode] = currColor;

		for (int x : adj.get(currNode)) {
			if (colors[x] == currColor) {
				return false;
			}
			if (colors[x] == -1) {
				if (!DFS(x, adj, colors, 1 - colors[currNode])) {
					return false;
				}
			}
		}

		return true;
	}

	public static void main(String[] args) {
		int[][] arr = { { 3, 2 }, { 2 }, { 0, 1, 3 }, { 0, 2 } };

		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int[] row : arr) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			adj.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isBipartite(adj));
	}
}