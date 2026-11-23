package com.java.strings;

/*
 * Problem: String Compression (LeetCode 443)
 * Approach: Two Pointers
 * 1. Use read pointer to traverse and count consecutive characters.
 * 2. Use write pointer to overwrite the array with each character.
 * 3. If count > 1, write each digit of the count.
 * 4. Return write as the length of the compressed string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 */
public class StringCompression {

	public static void main(String[] args) {
		char[] chars = { 'a', 'a', 'b', 'b', 'c', 'c', 'c' };
		int read = 0;
		int write = 0;

		while (read < chars.length) {
			char ch = chars[read];
			int count = 0;
			while (read < chars.length && ch == chars[read]) {
				read++;
				count++;
			}
			chars[write++] = ch;
			if (count > 1) {
				String dig = String.valueOf(count);

				for (int i = 0; i < dig.length(); i++) {
					chars[write++] = dig.charAt(i);
				}
			}
		}
		System.out.println(write);
	}

}
