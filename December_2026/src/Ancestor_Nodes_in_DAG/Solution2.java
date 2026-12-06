package Ancestor_Nodes_in_DAG;

import java.util.ArrayList;

public class Solution2 {
	public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			revAdj.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			for (int ele : adj.get(i)) {
				revAdj.get(ele).add(i);
			}
		}

		ArrayList<ArrayList<Integer>> res = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			res.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			boolean[] visited = new boolean[n];
			DFS(i, revAdj, visited);

			for (int j = 0; j < n; j++) {
				if (i != j && visited[j]) {
					res.get(i).add(j);
				}
			}
		}
		return res;
	}

	private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, adj, visited);
			}
		}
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

		Solution2 sol1 = new Solution2();
		ArrayList<ArrayList<Integer>> res = sol1.findAncestors(adj);
		for (ArrayList<Integer> ls : res) {
			System.out.print(ls + " ");
		}
	}
}
