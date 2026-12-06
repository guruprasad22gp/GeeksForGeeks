package Ancestor_Nodes_in_DAG;

import java.util.ArrayList;

public class Solution1 {
	public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		ArrayList<ArrayList<Integer>> res = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			res.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			int ancestor = i;
			DFS(ancestor, adj, i, res);
		}

		return res;
	}

	private void DFS(int ancestor, ArrayList<ArrayList<Integer>> adj, int currNode, ArrayList<ArrayList<Integer>> res) {
		for (int v : adj.get(currNode)) {
			if (res.get(v).isEmpty() || res.get(v).getLast() != ancestor) {
				res.get(v).add(ancestor);
			}
			DFS(ancestor, adj, v, res);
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

		Solution1 sol1 = new Solution1();
		ArrayList<ArrayList<Integer>> res = sol1.findAncestors(adj);
		for (ArrayList<Integer> ls : res) {
			System.out.print(ls + " ");
		}
	}
}
