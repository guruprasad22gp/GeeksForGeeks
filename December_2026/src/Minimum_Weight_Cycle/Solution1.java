package Minimum_Weight_Cycle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution1 {
	public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
		// code here
		int n = adj.size();
		int res = Integer.MAX_VALUE;

		for (int u = 0; u < n; u++) {
			for (ArrayList<Integer> x : adj.get(u)) {
				int v = x.get(0);
				int w = x.get(1);

				PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
					return Integer.compare(a[0], b[0]);
				});

				int[] distance = new int[n];
				Arrays.fill(distance, Integer.MAX_VALUE);
				queue.add(new int[] { 0, u });
				distance[u] = 0;

				while (!queue.isEmpty()) {
					int[] temp = queue.poll();
					int nextU = temp[1];
					int weight = temp[0];

					if (weight != distance[nextU]) {
						continue;
					}

					for (ArrayList<Integer> next : adj.get(nextU)) {
						int nextV = next.get(0);
						int nextW = next.get(1);

						if ((u == nextU && nextV == v && nextW == w) || (nextU == v && nextV == u && nextW == w)) {
							continue;
						}

						if (distance[nextV] > nextW + weight) {
							distance[nextV] = nextW + weight;
							queue.add(new int[] { distance[nextV], nextV });
						}
					}
				}

				if (distance[v] != Integer.MAX_VALUE) {
					res = Math.min(res, distance[v] + w);
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[][][] arr = { { { 1, 2 }, { 4, 3 } }, { { 0, 2 }, { 2, 2 }, { 3, 1 }, { 4, 1 } }, { { 1, 2 }, { 3, 4 } },
				{ { 1, 1 }, { 2, 4 } }, { { 1, 1 }, { 0, 3 } } };

		// 1) ArrayList<ArrayList<int[]>> - keeps each edge as {v, w}
		ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
		for (int[][] row : arr) {
			ArrayList<int[]> temp = new ArrayList<>();
			for (int[] edge : row) {
				temp.add(edge);
			}
			adj.add(temp);
		}

		// 2) ArrayList<ArrayList<ArrayList<Integer>>> - fully boxed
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
		System.out.println("Output: " + sol1.findMinCycle(adj2));
	}
}
