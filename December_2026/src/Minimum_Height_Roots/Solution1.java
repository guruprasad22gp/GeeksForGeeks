package Minimum_Height_Roots;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		int[] min = new int[n];

		for (int i = 0; i < n; i++) {
			min[i] = BFS(adj, i);
		}
		ArrayList<Integer> res = new ArrayList<>();
		int minDist = n;
		for (int i = 0; i < n; i++) {
			if (min[i] < minDist) {
				minDist = min[i];
				res.clear();
			}

			if (minDist == min[i]) {
				res.add(i);
			}
		}

		return res;
	}

	private int BFS(ArrayList<ArrayList<Integer>> adj, int source) {
		int n = adj.size();
		int[] distance = new int[n];
		Arrays.fill(distance, -1);
		Queue<Integer> queue = new LinkedList<>();
		queue.add(source);
		distance[source] = 0;

		while (!queue.isEmpty()) {
			int u = queue.poll();

			for (int v : adj.get(u)) {
				if (distance[v] == -1) {
					distance[v] = distance[u] + 1;
					queue.add(v);
				}
			}
		}

		int max = 0;
		for (int ele : distance) {
			max = Math.max(ele, max);
		}
		return max;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

		adj.add(new ArrayList<>(Arrays.asList(2)));
		adj.add(new ArrayList<>(Arrays.asList(2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1, 3)));
		adj.add(new ArrayList<>(Arrays.asList(2, 4)));
		adj.add(new ArrayList<>(Arrays.asList(3)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minHeightRoot(adj));
	}
}