package Longest_Cycle_in_Special_Graph;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	int result;

	public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
		result = 0;
		int n = adj.size();
		boolean[] recursion = new boolean[n];
		boolean[] visited = new boolean[n];
		int[] count = new int[n];
		Arrays.fill(count, 1);

		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				DFS(i, adj, recursion, visited, count);
			}
		}

		return result;
	}

	private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] recursion, boolean[] visited, int[] count) {
		recursion[u] = true;
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				count[v] = count[u] + 1;
				DFS(v, adj, recursion, visited, count);
			} else if (recursion[v]) {
				result = Math.max(count[u] - count[v] + 1, result);
			}
		}

		recursion[u] = false;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(5)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(4)));
		adj.add(new ArrayList<>(Arrays.asList(1)));
		adj.add(new ArrayList<>(Arrays.asList(6)));
		adj.add(new ArrayList<>(Arrays.asList(6)));
		adj.add(new ArrayList<>(Arrays.asList(3)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.longestCycle(adj));
	}
}