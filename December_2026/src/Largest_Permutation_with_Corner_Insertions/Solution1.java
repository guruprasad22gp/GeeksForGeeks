package Largest_Permutation_with_Corner_Insertions;

import java.util.ArrayList;

public class Solution1 {
	public ArrayList<Integer> largestPermutation(int[] arr) {
		ArrayList<Integer> res = new ArrayList<>();
		res.add(arr[0]);
		for (int i = 1; i < arr.length; i++) {
			if (res.getFirst() <= arr[i]) {
				res.addFirst(arr[i]);
			} else {
				res.addLast(arr[i]);
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int arr[] = { 2, 5, 1, 7, 3 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.largestPermutation(arr));
	}
}
