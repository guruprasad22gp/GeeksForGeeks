package Count_Strongly_Connected_Components;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Solution1 {
	public int countSCC(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();

		boolean[] visited = new boolean[n];
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				DFS(i, visited, stack, adj);
			}
		}

		ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			revAdj.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			for (int ele : adj.get(i)) {
				revAdj.get(ele).add(i);
			}
		}

		int count = 0;
		Arrays.fill(visited, false);
		while (!stack.isEmpty()) {
			int u = stack.pop();
			if (!visited[u]) {
				DFS(u, visited, revAdj);
				count++;
			}
		}

		return count;
	}

	private void DFS(int u, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, visited, adj);
			}
		}
	}

	private void DFS(int u, boolean[] visited, Stack<Integer> stack, ArrayList<ArrayList<Integer>> adj) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, visited, stack, adj);
			}
		}
		stack.add(u);
	}

	public static void main(String[] args) {
		int[][] arr = { { 1 }, { 2 }, { 0, 3 }, { 4 }, { 3, 5 }, {} };

		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int[] row : arr) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			adj.add(temp);
		}
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countSCC(adj));
	}
}