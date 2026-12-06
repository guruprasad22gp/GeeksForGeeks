package Ancestor_Nodes_in_DAG;

import java.util.ArrayList;
import java.util.Stack;
import java.util.TreeSet;

public class Solution3 {
	public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		Stack<Integer> stack = new Stack<>();
		boolean[] visited = new boolean[n];
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				DFS(i, adj, visited, stack);
			}
		}

		ArrayList<TreeSet<Integer>> result = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			result.add(new TreeSet<>());
		}

		while (!stack.isEmpty()) {
			int u = stack.pop();

			for (int v : adj.get(u)) {
				result.get(v).add(u);
				result.get(v).addAll(result.get(u));
			}
		}

		ArrayList<ArrayList<Integer>> res = new ArrayList<>();
		for (TreeSet<Integer> set : result) {
			res.add(new ArrayList<>(set));
		}

		return res;
	}

	private void DFS(int source, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
		visited[source] = true;
		for (int v : adj.get(source)) {
			if (!visited[v]) {
				DFS(v, adj, visited, stack);
			}
		}

		stack.add(source);
	}

	public static void main(String[] args) {
		int[][] arr = { { 1, 2 }, { 2 }, { 3 }, {} };

		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int[] row : arr) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			adj.add(temp);
		}

		Solution3 sol1 = new Solution3();
		ArrayList<ArrayList<Integer>> res = sol1.findAncestors(adj);
		for (ArrayList<Integer> ls : res) {
			System.out.print(ls + " ");
		}
	}
}
