package Nth_Term_of_Product_Sequence;

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution1 {
	long MOD = 1_000_000_007L;

	public int findNthTerm(int n, int[] arr) {
		Deque<Long> dq = new ArrayDeque<>();
		long product = 1;

		for (int ele : arr) {
			product = product * ele % MOD;
			dq.addLast((long) ele);
			n--;
			if (n == 0) {
				return (int) product;
			}
		}
		dq.addLast(product);

		while (n > 0) {
			long first = dq.pollFirst();
			product = product * power(first, MOD - 2) % MOD;
			product = product * dq.peekLast() % MOD;
			dq.addLast(product);
			n--;
		}
		return dq.peekLast().intValue();
	}

	private long power(long a, long b) {
		long r = 1;
		a %= MOD;

		while (b > 0) {
			if ((b & 1) == 1) {
				r = r * a % MOD;
			}

			a = a * a % MOD;
			b >>= 1;
		}

		return r;
	}

	public static void main(String[] args) {
		int n = 10;
		int arr[] = { 9, 8, 6, 4, 3 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.findNthTerm(n, arr));
	}
}