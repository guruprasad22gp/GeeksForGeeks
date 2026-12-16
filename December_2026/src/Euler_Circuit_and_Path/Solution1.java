package Euler_Circuit_and_Path;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
		// code here
		int n = adj.size();
		int oddDegree = 0;
		for (int i = 0; i < n; i++) {
			if (adj.get(i).size() % 2 == 1) {
				oddDegree++;
			}
		}

		int start = -1;
		for (int i = 0; i < n; i++) {
			if (adj.get(i).size() > 0) {
				start = i;
				break;
			}
		}

		if (start == -1) {
			return 2;
		}

		boolean[] visited = new boolean[n];
		DFS(start, adj, visited);

		for (int i = 0; i < n; i++) {
			if (adj.get(i).size() > 0 && !visited[i]) {
				return 0;
			}
		}

		if (oddDegree == 0) {
			return 2;
		}

		if (oddDegree == 2) {
			return 1;
		}

		return 0;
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
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(1, 2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isEulerCircuit(adj));
	}
}