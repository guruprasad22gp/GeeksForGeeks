package Minimum_Height_Roots;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution2 {
	public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		ArrayList<Integer> res = new ArrayList<>();
		if (n == 1) {
			res.add(0);
			return res;
		}
		int[] inDegree = new int[n];
		for (int i = 0; i < n; i++) {
			for (int v : adj.get(i)) {
				inDegree[v]++;
			}
		}

		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < n; i++) {
			if (inDegree[i] == 1) {
				queue.add(i);
				inDegree[i]--;
			}
		}

		while (n > 2) {
			int size = queue.size();
			n -= size;

			while (size > 0) {
				int u = queue.poll();
				for (int v : adj.get(u)) {
					inDegree[v]--;
					if (inDegree[v] == 1) {
						queue.add(v);
					}
				}
				size--;
			}
		}

		while (!queue.isEmpty()) {
			res.add(queue.poll());
		}

		return res;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

		adj.add(new ArrayList<>(Arrays.asList(2)));
		adj.add(new ArrayList<>(Arrays.asList(2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1, 3)));
		adj.add(new ArrayList<>(Arrays.asList(2, 4)));
		adj.add(new ArrayList<>(Arrays.asList(3)));

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.minHeightRoot(adj));
	}
}