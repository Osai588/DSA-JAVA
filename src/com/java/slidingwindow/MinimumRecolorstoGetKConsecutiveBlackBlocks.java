package com.java.slidingwindow;

/*
 * Problem: Minimum Recolors to Get K Consecutive Black Blocks
 * Approach: Fixed-Size Sliding Window
 * 1. Count white blocks in the first window of size k.
 * 2. Initialize min count with the first window's white count.
 * 3. Slide the window by adding the incoming block and removing
 *    the outgoing block from the count.
 * 4. Update min count to track the minimum white blocks in any window.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MinimumRecolorstoGetKConsecutiveBlackBlocks {

	public static void main(String[] args) {
		String blocks = "WBBWWBBWBW";
		int k = 7;
		int count = 0;

		for (int i = 0; i < k; i++) {
			char ch = blocks.charAt(i);
			if (ch == 'W') {
				count++;
			}
		}
		int mincount = count;
		for (int i = k; i < blocks.length(); i++) {
			char ch = blocks.charAt(i);
			if (ch == 'W') {
				count++;
			}
			char ch1 = blocks.charAt(i - k);
			if (ch1 == 'W') {
				count--;
			}
			mincount = Math.min(count, mincount);
		}
		System.out.println(mincount);

	}

}
