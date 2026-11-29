package Geek_s_Destination_with_Special_Jump;

public class Solution2 {
	static final long MOD = 1_000_000_007L;

	public int minTime(int a, int b, int d, int l, int r) {
		long g = a - b;
		long dLo = d - r, dHi = d - l;
		long cnt = dHi - dLo + 1;

		long sumD = ((dLo + dHi) * cnt / 2) % MOD;

		long sumK = (S(dHi - a, g) - S(dLo - a - 1, g)) % MOD;
		if (sumK < 0) {
			sumK += MOD;
		}
		long total = (sumD + 2L * b % MOD * sumK % MOD + cnt) % MOD;
		return (int) total;
	}

	private long S(long M, long g) {
		if (M <= 0) {
			return 0;
		}
		long q = M / g, rem = M % g;
		long full = (g * (q * (q + 1) / 2)) % MOD;
		long part = (rem % MOD) * ((q + 1) % MOD) % MOD;
		return (full + part) % MOD;
	}

	public static void main(String[] args) {
		int a = 2;
		int b = 1;
		int d = 5;
		int l = 3;
		int r = 4;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.minTime(a, b, d, l, r));
	}
}