package Reachable_Rooms;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution2 {
	int reachableRooms(int n, int gates[][]) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
		for (int i = 0; i <= n; i++) {
			adj.add(new ArrayList<>());
			revAdj.add(new ArrayList<>());
		}

		for (int[] x : gates) {
			int u = x[0];
			int v = x[1];
			adj.get(u).add(v);
			revAdj.get(v).add(u);
		}
		int u = -1;
		boolean[] visited = new boolean[n + 1];
		for (int i = 1; i <= n; i++) {
			if (!visited[i]) {
				DFS(i, revAdj, visited);
				u = i;
			}
		}

		Arrays.fill(visited, false);
		if (DFS(u, revAdj, visited) != n) {
			return 0;
		}
		Arrays.fill(visited, false);
		return DFS(u, adj, visited);
	}

	private int DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		visited[u] = true;
		int count = 1;
		for (int v : adj.get(u)) {
			if (!visited[v]) {
				count += DFS(v, adj, visited);
			}
		}

		return count;
	}

	public static void main(String[] args) {
		int n = 5;
		int gates[][] = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 4, 3 }, { 5, 4 } };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.reachableRooms(n, gates));
	}
}