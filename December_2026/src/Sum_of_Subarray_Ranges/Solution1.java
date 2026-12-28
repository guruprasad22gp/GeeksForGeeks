package Sum_of_Subarray_Ranges;

import java.util.Stack;

public class Solution1 {
	int n;

	public int subarrayRanges(int[] arr) {
		n = arr.length;
		int[] NSL = nsl(arr);
		int[] NSR = nsr(arr);
		int[] NGL = ngl(arr);
		int[] NGR = ngr(arr);

		int resMin = 0;
		int resMax = 0;
		for (int i = 0; i < n; i++) {
			int leftMin = i - NSL[i];
			int rightMin = NSR[i] - i;
			resMin += leftMin * rightMin * arr[i];

			int leftMax = i - NGL[i];
			int rightMax = NGR[i] - i;
			resMax += leftMax * rightMax * arr[i];
		}

		return resMax - resMin;
	}

	private int[] nsl(int[] arr) {
		int[] res = new int[n];
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < n; i++) {
			if (stack.isEmpty()) {
				res[i] = -1;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
					stack.pop();
				}
				res[i] = stack.isEmpty() ? -1 : stack.peek();
			}
			stack.add(i);
		}

		return res;
	}

	private int[] ngl(int[] arr) {
		int[] res = new int[n];
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < n; i++) {
			if (stack.isEmpty()) {
				res[i] = -1;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
					stack.pop();
				}
				res[i] = stack.isEmpty() ? -1 : stack.peek();
			}
			stack.add(i);
		}

		return res;
	}

	private int[] nsr(int[] arr) {
		int[] res = new int[n];
		Stack<Integer> stack = new Stack<>();

		for (int i = n - 1; i >= 0; i--) {
			if (stack.isEmpty()) {
				res[i] = n;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
					stack.pop();
				}
				res[i] = stack.isEmpty() ? n : stack.peek();
			}
			stack.add(i);
		}

		return res;
	}

	private int[] ngr(int[] arr) {
		int[] res = new int[n];
		Stack<Integer> stack = new Stack<>();

		for (int i = n - 1; i >= 0; i--) {
			if (stack.isEmpty()) {
				res[i] = n;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
					stack.pop();
				}
				res[i] = stack.isEmpty() ? n : stack.peek();
			}
			stack.add(i);
		}

		return res;
	}

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.subarrayRanges(arr));
	}
}