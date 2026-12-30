package Bridge_and_Torch;

import java.util.Arrays;

public class Solution1 {
	public int minTime(int[] times) {
		Arrays.sort(times);
		int total = 0;
		int n = times.length;

		while (n > 3) {
			int first = times[0];
			int second = times[1];
			int last = times[n - 1];
			int secLast = times[n - 2];
			int ways1 = first + 2 * second + last;
			int ways2 = 2 * first + secLast + last;
			total += Math.min(ways1, ways2);
			n -= 2;
		}

		if (n == 3) {
			total += times[0] + times[1] + times[2];
		} else if (n == 2) {
			total += times[1];
		} else if (n == 1) {
			total += times[0];
		}

		return total;
	}

	public static void main(String[] args) {
		int times[] = { 1, 2, 5, 8 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minTime(times));
	}
}