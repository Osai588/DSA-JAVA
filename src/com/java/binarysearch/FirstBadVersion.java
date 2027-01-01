package com.java.binarysearch;
/*
 * Problem: First Bad Version (LeetCode 278)
 * Approach: Binary Search
 * 1. Initialize the search range from version 1 to n.
 * 2. Calculate the middle version.
 * 3. If the middle version is bad, move the right pointer to mid
 *    because an earlier bad version may exist.
 * 4. If the middle version is good, move the left pointer to mid + 1.
 * 5. Continue until left and right pointers meet.
 * 6. Return left as the first bad version.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

class VersionControl {

	static int firstBad = 3;

	static boolean isBadVersion(int version) {
		return version >= firstBad;
	}
}

class Solution29 extends VersionControl {

	public static int firstBadVersion(int n) {
		int l = 1;
		int r = n;

		while (l < r) {
			int mid = l + (r - l) / 2;

			if (isBadVersion(mid)) {
				r = mid;
			} else {
				l = mid + 1;
			}
		}
		return l;
	}

}

public class FirstBadVersion {

	public static void main(String[] args) {
		int n = 5;

		System.out.println(Solution29.firstBadVersion(n));
	}

}
