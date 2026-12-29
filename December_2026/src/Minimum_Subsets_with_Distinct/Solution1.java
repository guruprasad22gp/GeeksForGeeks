package Minimum_Subsets_with_Distinct;

import java.util.HashMap;

public class Solution1 {
	public int minSubsets(int[] arr) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : arr) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}

		int max = 0;
		for (int ele : map.values()) {
			max = Math.max(max, ele);
		}

		return max;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minSubsets(nums));
	}
}