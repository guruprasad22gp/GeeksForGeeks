package Split_into_Sorted_Subsequences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

public class Solution1 {
	public int minDecreasingSub(ArrayList<Integer> arr) {
		Vector<Integer> list = new Vector<>();
		for (int ele : arr) {
			int index = binarySearch(list, ele);

			if (index == -1) {
				list.add(ele);
			} else {
				list.set(index, ele);
			}
		}

		return list.size();
	}

	private int binarySearch(Vector<Integer> nums, int key) {
		int low = 0;
		int high = nums.size() - 1;
		int res = -1;

		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (nums.get(mid) > key) {
				res = mid;
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}

		return res;
	}

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 3, 3));
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minDecreasingSub(arr));
	}
}