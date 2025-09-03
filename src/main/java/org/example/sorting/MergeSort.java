package org.example.sorting;

public class MergeSort {

    public static void sort(int[] array, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            sort(array, left, mid);
            sort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private static void merge(int[] array, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] l = new int[n1];
        int[] r = new int[n2];
        System.arraycopy(array, left, l, 0, n1);
        System.arraycopy(array, mid + 1, r, 0, n2);

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (l[i] <= r[j]) {
                array[k] = l[i];
                i++;
            } else {
                array[k] = r[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = l[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = r[j];
            j++;
            k++;
        }
    }
}
