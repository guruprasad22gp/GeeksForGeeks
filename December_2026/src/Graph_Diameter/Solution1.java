package Graph_Diameter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public int diameter(ArrayList<ArrayList<Integer>> adj) {
		int[] nodeDetails = BFS(0, adj);
		return BFS(nodeDetails[1], adj)[0];
	}

	private int[] BFS(int source, ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		Queue<Integer> queue = new LinkedList<>();
		int[] distance = new int[n];
		boolean[] visited = new boolean[n];
		queue.add(source);
		while (!queue.isEmpty()) {
			int u = queue.poll();
			visited[u] = true;
			for (int v : adj.get(u)) {
				if (!visited[v]) {
					distance[v] = distance[u] + 1;
					queue.add(v);
				}
			}
		}

		int maxDistance = 0;
		int node = source;

		for (int i = 0; i < n; i++) {
			if (maxDistance < distance[i]) {
				maxDistance = distance[i];
				node = i;
			}
		}

		return new int[] { maxDistance, node };
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

		adj.add(new ArrayList<>(Arrays.asList(1, 4)));
		adj.add(new ArrayList<>(Arrays.asList(0, 3, 2)));
		adj.add(new ArrayList<>(Arrays.asList(1, 5)));
		adj.add(new ArrayList<>(Arrays.asList(1)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(2)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.diameter(adj));
	}
}