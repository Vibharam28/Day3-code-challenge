package com.code;

public class SelectionSort {
	public static void main(String[] args) {
		int[] arr = { 5, 3, 8, 4, 2 };

		for (int i = 0; i < arr.length - 1; i++) {
			int minIdx = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIdx]) {
					minIdx = j;
				}
			}
			// swap
			int temp = arr[minIdx];
			arr[minIdx] = arr[i];
			arr[i] = temp;
		}

		System.out.print("Selection Sort Output: ");
		for (int i : arr) {
			System.out.print(i + " ");
		}
	}
}
