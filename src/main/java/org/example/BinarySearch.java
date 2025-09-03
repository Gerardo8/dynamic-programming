package org.example;

import org.example.sorting.QuickSort;

import java.util.Arrays;

public class BinarySearch {

    public static int search(final int[] array, final int target) {

        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            }

            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static int searchRecursive(final int[] array, final int left, final int right, final int target) {

        if (right >= left) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            }

            if (array[mid] > target) {
                return searchRecursive(array, left, mid - 1, target);
            }

            return searchRecursive(array, mid + 1, right, target);
        }
        return -1;
    }

    public static void main(String[] args) {
        final int[] array = {2, 5, 8, 3, 6, 1, 8, 3, 9};

        QuickSort.sort(array, 0, array.length - 1);
        System.out.println(Arrays.toString(array));
        System.out.println(search(array, 8));
        System.out.println(searchRecursive(array, 0, array.length - 1, 8));
    }
}
