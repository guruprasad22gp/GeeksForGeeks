package Initial_Arrangement_of_Cards;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public ArrayList<Integer> rotation(int n) {
		Queue<Integer> queue = new LinkedList<>();
		ArrayList<Integer> res = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			res.add(-1);
			queue.add(i);
		}

		for (int k = 1; k <= n; k++) {
			for (int j = 0; j < k; j++) {
				queue.add(queue.poll());
			}

			int idx = queue.poll();
			res.set(idx, k);
		}

		return res;
	}

	public static void main(String[] args) {
		int n = 4;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.rotation(n));
	}
}