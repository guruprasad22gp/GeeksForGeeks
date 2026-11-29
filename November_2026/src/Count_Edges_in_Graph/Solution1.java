package Count_Edges_in_Graph;

import java.util.ArrayList;

public class Solution1 {
	public int countEdges(ArrayList<ArrayList<Integer>> adj) {
		int total = 0;
		for (ArrayList<Integer> ls : adj) {
			total += ls.size();
		}

		return total / 2;
	}

	public static void main(String[] args) {
		int[][] adj = { { 1, 2 }, { 0, 2 }, { 0, 1, 3 }, { 2 } };

		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for (int[] row : adj) {
			ArrayList<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			list.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countEdges(list));
	}
}
