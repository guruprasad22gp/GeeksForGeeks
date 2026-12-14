package Shortest_Cycle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		int res = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
			Queue<Integer> queue = new LinkedList<>();
			int[] distance = new int[n];
			Arrays.fill(distance, -1);
			int[] parent = new int[n];
			Arrays.fill(parent, -1);
			queue.add(i);
			distance[i] = 0;

			while (!queue.isEmpty()) {
				int u = queue.poll();
				for (int v : adj.get(u)) {
					if (distance[v] == -1) {
						distance[v] = distance[u] + 1;
						parent[v] = u;
						queue.add(v);
					} else if (v != parent[u]) {
						int len = distance[u] + distance[v] + 1;
						res = Math.min(res, len);
					}
				}
			}
		}

		return res == Integer.MAX_VALUE ? -1 : res;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

		adj.add(new ArrayList<>(Arrays.asList(5, 6)));
		adj.add(new ArrayList<>(Arrays.asList(5, 6, 4)));
		adj.add(new ArrayList<>(Arrays.asList(6, 3)));
		adj.add(new ArrayList<>(Arrays.asList(2, 4)));
		adj.add(new ArrayList<>(Arrays.asList(3, 1)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1, 2)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.shortCycle(adj));
	}
}