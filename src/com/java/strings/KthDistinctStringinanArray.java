package com.java.strings;

import java.util.HashMap;
import java.util.Map;

class Solution28 {
	public static String kthDistinct(String[] arr, int k) {
		Map<String, Integer> map = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			if (map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i]) + 1);
			} else {
				map.put(arr[i], 1);
			}
		}
		int count = 0;

		for (int i = 0; i < arr.length; i++) {

			if (map.get(arr[i]) == 1) {

				count++;

				if (count == k) {
					return arr[i];
				}
			}
		}

		return "";
	}
}

public class KthDistinctStringinanArray {

	public static void main(String[] args) {
		String[] arr = { "d", "b", "c", "b", "c", "a" };
		int k = 2;

		System.out.println(Solution28.kthDistinct(arr, k));
	}

}
