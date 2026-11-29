package Range_Vowel_Count_Queries;

import java.util.ArrayList;

class SegmentTree {
	int n;
	int[] tree;

	SegmentTree(String s) {
		n = s.length();
		tree = new int[4 * n];
		build(0, 0, n - 1, s);
	}

	void build(int i, int start, int end, String s) {
		if (start == end) {
			boolean ans = checkVowel(s.charAt(start));
			tree[i] = ans ? 1 : 0;
			return;
		}

		int mid = start + (end - start) / 2;
		build(2 * i + 1, start, mid, s);
		build(2 * i + 2, mid + 1, end, s);
		tree[i] = tree[2 * i + 1] + tree[2 * i + 2];
	}

	int query(int left, int right) {
		return query(0, 0, n - 1, left, right);
	}

	private int query(int i, int start, int end, int left, int right) {
		if (left > end || right < start) {
			return 0;
		}

		if (left <= start && right >= end) {
			return tree[i];
		}

		int mid = start + (end - start) / 2;

		return query(2 * i + 1, start, mid, left, right) + query(2 * i + 2, mid + 1, end, left, right);
	}

	private boolean checkVowel(char ch) {
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}
}

public class Solution2 {
	public ArrayList<Integer> countVowels(String s, int[][] queries) {
		SegmentTree st = new SegmentTree(s);
		ArrayList<Integer> res = new ArrayList<>();

		for (int x[] : queries) {
			int left = x[0];
			int right = x[1];
			res.add(st.query(left, right));
		}
		return res;
	}

	public static void main(String[] args) {
		String s = "geeksforgeeks";
		int queries[][] = { { 1, 3 }, { 2, 4 }, { 1, 9 } };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.countVowels(s, queries));
	}
}