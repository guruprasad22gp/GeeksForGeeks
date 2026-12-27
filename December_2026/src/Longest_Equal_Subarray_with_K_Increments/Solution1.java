package Longest_Equal_Subarray_with_K_Increments;

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution1 {
	public int longestEqualK(int[] arr, int k) {
		int n = arr.length;

		Deque<Integer> dq = new ArrayDeque<>();
		int left = 0;
		int res = 0;
		long currentSum = 0;

		for (int right = 0; right < n; right++) {
			currentSum += arr[right];

			while (!dq.isEmpty() && arr[right] > arr[dq.peekLast()]) {
				dq.pollLast();
			}
			dq.addLast(right);

			while (true) {
				long actualSum = (long) arr[dq.peekFirst()] * (right - left + 1);
				if (actualSum - currentSum <= k) {
					break;
				}

				currentSum -= arr[left];
				if (dq.peekFirst() <= left) {
					dq.pollFirst();
				}
				left++;
			}

			res = Math.max(res, right - left + 1);
		}
		return res;
	}

	public static void main(String[] args) {
		int arr[] = { 2, 4, 8, 5, 9, 6 };
		int k = 6;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.longestEqualK(arr, k));
	}
}