package Reachable_Rooms;

import java.util.ArrayList;

public class Solution1 {
	public int reachableRooms(int n, int gates[][]) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int i = 0; i <= n; i++) {
			adj.add(new ArrayList<>());
		}

		for (int[] x : gates) {
			int u = x[0];
			int v = x[1];
			adj.get(u).add(v);
		}

		int[] res = new int[n + 1];
		for (int i = 1; i <= n; i++) {
			boolean[] visited = new boolean[n + 1];
			DFS(i, adj, visited, res);
		}
		int result = 0;
		for (int i = 1; i <= n; i++) {
			if (res[i] == n) {
				result++;
			}
		}

		return result;
	}

	private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int[] count) {
		visited[u] = true;
		count[u]++;
		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, adj, visited, count);
			}
		}
	}

	public static void main(String[] args) {
		int n = 5;
		int gates[][] = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 4, 3 }, { 5, 4 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.reachableRooms(n, gates));
	}
}