package Subarrays_with_Max_in_Range;

public class Solution1 {
	public int countSubarrays(int[] arr, int l, int r) {
		return solve(arr, r) - solve(arr, l - 1);
	}

	private int solve(int[] arr, int x) {
		int i = 0;
		long res = 0;
		int n = arr.length;

		while (i < n) {
			int j = i;
			while (j < n && arr[j] <= x) {
				j++;
			}

			long len = j - i;
			long sum = (len * (len + 1)) / 2;
			res = res + sum;
			i = ++j;
		}

		return (int) res;
	}

	public static void main(String[] args) {
		int arr[] = { 3, 1, 6, 4 };
		int l = 3;
		int r = 6;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countSubarrays(arr, l, r));
	}
}