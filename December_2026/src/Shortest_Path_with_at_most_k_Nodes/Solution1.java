package Shortest_Path_with_at_most_k_Nodes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution1 {
	public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
		ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}

		for (int[] x : edges) {
			int u = x[0];
			int v = x[1];
			int w = x[2];
			adj.get(u).add(new int[] { v, w });
		}

		int[][] distance = new int[V][k + 2];
		for (int[] x : distance) {
			Arrays.fill(x, Integer.MAX_VALUE);
		}

		PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
			return Integer.compare(a[1], b[1]);
		});

		queue.add(new int[] { src, 0, 0 });
		distance[src][0] = 0;

		while (!queue.isEmpty()) {
			int[] temp = queue.poll();
			int u = temp[0];
			int weight = temp[1];
			int count = temp[2];

			if (weight > distance[u][count]) {
				continue;
			}

			if (u == dst) {
				return weight;
			}

			for (int[] v : adj.get(u)) {
				int nextU = v[0];
				int nextWeight = v[1];

				int newCount = count + 1;

				if (newCount > k + 1) {
					continue;
				}

				int newWeight = weight + nextWeight;
				if (newWeight < distance[nextU][newCount]) {
					distance[nextU][newCount] = newWeight;
					queue.add(new int[] { nextU, newWeight, newCount });
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		int V = 6;
		int edges[][] = { { 0, 1, 10 }, { 1, 2, 20 }, { 1, 3, 10 }, { 2, 5, 30 }, { 3, 4, 10 }, { 4, 5, 10 } };
		int src = 0;
		int dst = 5;
		int k = 2;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.findCheapestCost(V, edges, src, dst, k));
	}
}