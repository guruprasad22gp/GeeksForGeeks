package Longest_Common_Substring;

public class Solution3 {
	public int longCommSubstr(String s1, String s2) {
		int m = s1.length();
		int n = s2.length();
		int[][] dp = new int[m + 1][n + 1];
		int best = 0;
		for (int i = m - 1; i >= 0; i--) {
			for (int j = n - 1; j >= 0; j--) {
				if (s1.charAt(i) == s2.charAt(j)) {
					dp[i][j] = 1 + dp[i + 1][j + 1];
				}

				best = Math.max(dp[i][j], best);
			}
		}

		return best;
	}

	public static void main(String[] args) {
		String s1 = "acbc";
		String s2 = "abc";
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.longCommSubstr(s1, s2));
	}
}