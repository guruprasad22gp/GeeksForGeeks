package Level_of_Node;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
		int n = adj.size();
		boolean[] visited = new boolean[n];

		Queue<Integer> queue = new LinkedList<>();
		queue.add(0);
		visited[0] = true;

		int level = 0;
		while (!queue.isEmpty()) {
			int size = queue.size();

			while (size > 0) {
				int u = queue.poll();

				if (u == x) {
					return level;
				}

				for (int v : adj.get(u)) {
					if (!visited[v]) {
						visited[v] = true;
						queue.add(v);
					}
				}
				size--;
			}
			level++;
		}

		return -1;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(1, 2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 3)));
		adj.add(new ArrayList<>(Arrays.asList(0, 4)));
		adj.add(new ArrayList<>(Arrays.asList(1)));
		adj.add(new ArrayList<>(Arrays.asList(2)));
		int x = 4;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.nodeLevel(adj, x));
	}
}
