package Initial_Arrangement_of_Cards;

import java.util.ArrayList;

class SegmentTree {
	int[] tree;

	SegmentTree(int n) {
		tree = new int[4 * n];
		build(0, 0, n - 1);
	}

	public void build(int i, int start, int end) {
		if (start == end) {
			tree[i] = 1;
			return;
		}

		int mid = start + (end - start) / 2;
		build(2 * i + 1, start, mid);
		build(2 * i + 2, mid + 1, end);
		tree[i] = tree[2 * i + 1] + tree[2 * i + 2];
	}

	public void update(int i, int start, int end, int k) {
		if (start == end) {
			tree[i] = 0;
			return;
		}

		int mid = start + (end - start) / 2;
		if (k <= mid) {
			update(2 * i + 1, start, mid, k);
		} else {
			update(2 * i + 2, mid + 1, end, k);
		}

		tree[i] = tree[2 * i + 1] + tree[2 * i + 2];
	}

	public int query(int i, int start, int end, int k) {
		if (start == end) {
			return start;
		}

		int mid = start + (end - start) / 2;
		if (tree[2 * i + 1] >= k) {
			return query(2 * i + 1, start, mid, k);
		} else {
			return query(2 * i + 2, mid + 1, end, k - tree[2 * i + 1]);
		}
	}
}

public class Solution2 {
	public ArrayList<Integer> rotation(int n) {
		SegmentTree st = new SegmentTree(n);
		int start = 0;
		int[] ans = new int[n];
		for (int k = 1; k <= n; k++) {
			int m = n - k + 1;
			int target = (start + k) % m;
			int pos = st.query(0, 0, n - 1, target + 1);
			ans[pos] = k;
			st.update(0, 0, n - 1, pos);
			if (m > 1) {
				start = target % (m - 1);
			}
		}

		ArrayList<Integer> res = new ArrayList<>();
		for (int ele : ans) {
			res.add(ele);
		}

		return res;
	}

	public static void main(String[] args) {
		int n = 4;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.rotation(n));
	}
}