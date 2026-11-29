package Range_Vowel_Count_Queries;

import java.util.ArrayList;

public class Solution1 {
	public ArrayList<Integer> countVowels(String s, int[][] queries) {
		int n = s.length();
		int[] prefix = new int[n];
		prefix[0] = isVowel(s.charAt(0)) ? 1 : 0;
		for (int i = 1; i < n; i++) {
			char ch = s.charAt(i);
			boolean ans = isVowel(ch);
			prefix[i] = prefix[i - 1] + (ans ? 1 : 0);
		}

		ArrayList<Integer> res = new ArrayList<>();
		for (int i = 0; i < queries.length; i++) {
			int u = queries[i][0];
			int v = queries[i][1];
			int result = prefix[v] - (u > 0 ? prefix[u - 1] : 0);
			res.add(result);
		}

		return res;
	}

	private boolean isVowel(char ch) {
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}

	public static void main(String[] args) {
		String s = "geeksforgeeks";
		int queries[][] = { { 1, 3 }, { 2, 4 }, { 1, 9 } };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countVowels(s, queries));
	}
}