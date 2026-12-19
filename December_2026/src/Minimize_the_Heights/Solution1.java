package Minimize_the_Heights;

import java.util.Arrays;

public class Solution1 {
	public int getMinDiff(int[] arr, int k) {
		Arrays.sort(arr);
		int min = arr[0];
		int max = arr[arr.length - 1];

		int res = max - min;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] - k < 0) {
				continue;
			}

			int minEle = Math.min(min + k, arr[i] - k);
			int maxEle = Math.max(arr[i - 1] + k, max - k);
			res = Math.min(maxEle - minEle, res);
		}

		return res;
	}

	public static void main(String[] args) {
		int nums[] = { 3, 9, 12, 16, 20 };
		int k = 3;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.getMinDiff(nums, k));
	}
}