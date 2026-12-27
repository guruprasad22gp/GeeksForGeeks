package Minimum_Deques_to_Sort_Array;

import java.util.Arrays;

public class Solution1 {
	public int minDeques(int[] arr) {
		int n = arr.length;
		int[][] nums = new int[n][2];
		for (int i = 0; i < n; i++) {
			nums[i][0] = arr[i];
			nums[i][1] = i;
		}

		Arrays.sort(nums, (a, b) -> {
			return Integer.compare(a[0], b[0]);
		});

		int count = 1;
		boolean increasingOrder = false;
		for (int i = 1; i < n; i++) {
			if (nums[i][1] > nums[i - 1][1]) {
				increasingOrder = true;
			} else if (increasingOrder) {
				count++;
				increasingOrder = false;
			}
		}

		return count;
	}

	public static void main(String[] args) {
		int arr[] = { 3, 6, 0, 9, 5, 4 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minDeques(arr));
	}
}
