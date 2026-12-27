package Lexicographically_Largest_Bitonic_Sequence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution1 {
	public int[] bitonicArray(int n, int l, int r) {
		List<Integer> res = new ArrayList<>();
		int i = r;
		while (i >= l && res.size() < n - 1) {
			res.addLast(i);
			i--;
		}
		i = r - 1;
		while (i >= l && res.size() < n) {
			res.addFirst(i);
			i--;
		}

		if (res.size() < n) {
			return new int[] { -1 };
		} else {
			int[] arr = new int[n];
			i = 0;
			for (int ele : res) {
				arr[i++] = ele;
			}

			return arr;
		}
	}

	public static void main(String[] args) {
		int n = 7;
		int l = 2;
		int r = 5;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.bitonicArray(n, l, r)));
	}
}