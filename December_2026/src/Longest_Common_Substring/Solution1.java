package Longest_Common_Substring;

public class Solution1 {
	int m;
	int n;

	public int longCommSubstr(String s1, String s2) {
		m = s1.length();
		n = s2.length();
		return solve(0, 0, 0, s1, s2);
	}

	private int solve(int i, int j, int count, String s1, String s2) {
		if (i >= m || j >= n) {
			return count;
		}

		int best = count;
		if (s1.charAt(i) == s2.charAt(j)) {
			best = Math.max(best, solve(i + 1, j + 1, count + 1, s1, s2));
		}
		best = Math.max(best, solve(i + 1, j, 0, s1, s2));
		best = Math.max(best, solve(i, j + 1, 0, s1, s2));

		return best;
	}

	public static void main(String[] args) {
		String s1 = "acbc";
		String s2 = "abc";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.longCommSubstr(s1, s2));
	}
}