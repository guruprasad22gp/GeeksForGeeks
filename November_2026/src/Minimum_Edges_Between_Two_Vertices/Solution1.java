package Minimum_Edges_Between_Two_Vertices;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
		Queue<Integer> queue = new LinkedList<>();
		int count = 0;
		int n = adj.size();
		boolean[] visited = new boolean[n];
		queue.add(u);

		while (!queue.isEmpty()) {
			int size = queue.size();
			while (size > 0) {
				size--;
				int x = queue.poll();
				visited[x] = true;

				if (x == v) {
					return count;
				}

				for (int y : adj.get(x)) {
					if (!visited[y]) {
						queue.add(y);
					}
				}
			}
			count++;
		}
		return -1;
	}

	public static void main(String[] args) {
		int[][] adj = { { 1 }, { 0, 2 }, { 1, 3 }, { 2, 4, 5 }, { 3, 5 }, { 4, 3 } };
		int u = 2, v = 5;

		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for (int[] row : adj) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			list.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minEdges(list, u, v));
	}
}