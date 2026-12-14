package Minimum_Spanning_Tree;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class Solution1 {
	public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
		int n = adj.size();
		PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
			return Integer.compare(a[0], b[0]);
		});

		boolean[] visited = new boolean[n];

		queue.add(new int[] { 0, 0 });
		int sum = 0;

		while (!queue.isEmpty()) {
			int[] temp = queue.poll();
			int w = temp[0];
			int u = temp[1];

			if (visited[u]) {
				continue;
			}
			sum += w;
			visited[u] = true;

			for (ArrayList<Integer> nextU : adj.get(u)) {
				int nextV = nextU.get(0);
				int nextW = nextU.get(1);
				if (!visited[nextV]) {
					queue.add(new int[] { nextW, nextV });
				}
			}
		}

		return sum;
	}

	public static void main(String[] args) {
		int[][][] arr = { { { 1, 5 }, { 2, 1 } }, { { 0, 5 }, { 2, 3 } }, { { 0, 1 }, { 1, 3 } } };

		ArrayList<ArrayList<ArrayList<Integer>>> adj2 = new ArrayList<>();
		for (int[][] row : arr) {
			ArrayList<ArrayList<Integer>> temp = new ArrayList<>();
			for (int[] edge : row) {
				ArrayList<Integer> e = new ArrayList<>();
				for (int x : edge)
					e.add(x);
				temp.add(e);
			}
			adj2.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.primMST(adj2));

	}
}
