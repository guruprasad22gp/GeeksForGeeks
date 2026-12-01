package Count_Paths_Between_Two_Vertices;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	int[] dp;
	int MOD = 1_000_000_007;

	public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
		int n = adj.size();
		boolean[] visited = new boolean[n];
		dp = new int[n];
		Arrays.fill(dp, -1);
		return DFS(u, v, adj, visited);
	}

	private int DFS(int source, int target, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		if (source == target) {
			return 1;
		}

		if (dp[source] != -1) {
			return dp[source];
		}

		visited[source] = true;

		int res = 0;
		for (int x : adj.get(source)) {
			if (!visited[x]) {
				res = (res + DFS(x, target, adj, visited)) % MOD;
			}
		}

		visited[source] = false;

		return dp[source] = res;
	}

	public static void main(String[] args) {
		int[][] adj = { { 1 }, {} };
		int u = 0, v = 1;

		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for (int[] row : adj) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			list.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countPaths(list, u, v));
	}
}