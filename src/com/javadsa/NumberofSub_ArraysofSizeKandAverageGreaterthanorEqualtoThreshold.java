package com.javadsa;

/*
 * Problem: Number of Sub-arrays of Size K and Average >= Threshold
 * Approach: Sliding Window
 * 1. Calculate the sum of the first k elements.
 * 2. Check whether the first window meets the required threshold.
 * 3. Slide the window by adding the incoming element and
 *    subtracting the outgoing element.
 * 4. Count windows whose sum >= k * threshold.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class NumberofSub_ArraysofSizeKandAverageGreaterthanorEqualtoThreshold {

	public static void main(String[] args) {

		int[] arr = { 2, 2, 2, 2, 5, 5, 5, 8 };
		int k = 3;
		int threshold = 4;
		int sum = 0;
		for (int i = 0; i < k; i++) {
			sum += arr[i];
		}
		int count = 0;
		if (sum / k >= threshold) {
			count++;
		}
		for (int i = k; i < arr.length; i++) {
			sum = sum + arr[i] - arr[i - k];
			if (sum / k >= threshold) {
				count++;
			}
		}
		System.out.println(count);
	}

}
