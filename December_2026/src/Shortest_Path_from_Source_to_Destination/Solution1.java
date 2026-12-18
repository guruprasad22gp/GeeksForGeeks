package Shortest_Path_from_Source_to_Destination;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution1 {
	public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
		int n = adj.size();
		int[] distance = new int[n + 1];
		Arrays.fill(distance, Integer.MAX_VALUE);
		PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
			return Integer.compare(a[0], b[0]);
		});

		distance[dest] = 0;
		queue.add(new int[] { 0, dest });

		while (!queue.isEmpty()) {
			int[] temp = queue.poll();
			int d = temp[0];
			int u = temp[1];

			if (d > distance[u]) {
				continue;
			}

			for (ArrayList<Integer> ls : adj.get(u - 1)) {
				int v = ls.get(0);
				int w = ls.get(1);

				if (distance[v] > d + w) {
					distance[v] = d + w;
					queue.add(new int[] { distance[v], v });
				}
			}
		}

		ArrayList<Integer> res = new ArrayList<>();
		if (distance[src] == Integer.MAX_VALUE) {
			res.add(-1);
			return res;
		}

		res.add(src);
		int u = src;

		while (u != dest) {
			int next = Integer.MAX_VALUE;

			for (ArrayList<Integer> ls : adj.get(u - 1)) {
				int v = ls.get(0);
				int w = ls.get(1);

				if (distance[v] != Integer.MAX_VALUE && distance[u] == distance[v] + w) {
					next = Math.min(v, next);
				}
			}

			u = next;
			res.add(u);
		}
		return res;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

		adj.add(new ArrayList<>(
				Arrays.asList(new ArrayList<>(Arrays.asList(2, 2)), new ArrayList<>(Arrays.asList(4, 1)))));

		adj.add(new ArrayList<>(Arrays.asList(new ArrayList<>(Arrays.asList(1, 2)),
				new ArrayList<>(Arrays.asList(5, 5)), new ArrayList<>(Arrays.asList(3, 4)))));

		adj.add(new ArrayList<>(Arrays.asList(new ArrayList<>(Arrays.asList(2, 4)),
				new ArrayList<>(Arrays.asList(4, 3)), new ArrayList<>(Arrays.asList(5, 1)))));

		adj.add(new ArrayList<>(
				Arrays.asList(new ArrayList<>(Arrays.asList(1, 1)), new ArrayList<>(Arrays.asList(3, 3)))));

		adj.add(new ArrayList<>(
				Arrays.asList(new ArrayList<>(Arrays.asList(2, 5)), new ArrayList<>(Arrays.asList(3, 1)))));

		int src = 1, dest = 5;

		Solution1 sol1 = new Solution1();
		System.out.println("Output:" + sol1.shortestPath(adj, src, dest));
	}
}