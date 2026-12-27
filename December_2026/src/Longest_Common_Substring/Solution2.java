package Longest_Common_Substring;

import java.util.Arrays;

public class Solution2 {
	int m;
	int n;
	int[][][] dp;

	public int longCommSubstr(String s1, String s2) {
		m = s1.length();
		n = s2.length();
		dp = new int[m][n][Math.min(m, n)];
		for (int[][] x : dp) {
			for (int[] y : x) {
				Arrays.fill(y, -1);
			}
		}
		return solve(0, 0, 0, s1, s2);
	}

	private int solve(int i, int j, int count, String s1, String s2) {
		if (i >= m || j >= n) {
			return count;
		}

		if (dp[i][j][count] != -1) {
			return dp[i][j][count];
		}

		int best = count;
		if (s1.charAt(i) == s2.charAt(j)) {
			best = Math.max(best, solve(i + 1, j + 1, count + 1, s1, s2));
		}
		best = Math.max(best, solve(i + 1, j, 0, s1, s2));
		best = Math.max(best, solve(i, j + 1, 0, s1, s2));

		return dp[i][j][count] = best;
	}

	public static void main(String[] args) {
		String s1 = "acbc";
		String s2 = "abc";
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.longCommSubstr(s1, s2));
	}
}