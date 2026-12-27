package Original_Array_from_Prefix_Sums;

import java.util.ArrayList;

public class Solution1 {
	public ArrayList<Integer> decodeArray(int[] presum) {
		ArrayList<Integer> res = new ArrayList<>();
		res.add(presum[0]);
		for (int i = 1; i < presum.length; i++) {
			res.add(presum[i] - presum[i - 1]);
		}
		return res;
	}

	public static void main(String[] args) {
		int presum[] = { 5, 7, 10, 11, 18 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.decodeArray(presum));
	}
}