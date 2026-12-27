package Total_Point_Counts_from_Intervals;

import java.util.Arrays;

public class Solution2 {
	public int[] pointCounts(int n, int[][] intervals) {
		int[] arr = new int[n];
		for (int[] x : intervals) {
			int left = x[0];
			int right = x[1];
			int val = x[2];
			arr[left] += val;
			if (right + 1 < n) {
				arr[right + 1] += -val;
			}
		}

		for (int i = 1; i < n; i++) {
			arr[i] += arr[i - 1];
		}

		return arr;
	}

	public static void main(String[] args) {
		int n = 5;
		int intervals[][] = { { 0, 1, 9 }, { 1, 3, 5 }, { 2, 4, 7 } };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.pointCounts(n, intervals)));
	}
}