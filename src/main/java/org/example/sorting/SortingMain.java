package org.example.sorting;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

public class SortingMain {

    public static void main(String[] args) {
        // Bubble Sort
        final LocalTime bubbleNow = LocalTime.now();
        final int[] arrayBubble = {33, 12, 45, 29, 21, 78, 10, 45, 99, 65, 55, 23, 34, 42, 3, 87, 66, 4, 69};

        System.out.println(Arrays.toString(arrayBubble));
        BubbleSort.sort(arrayBubble);
        System.out.println(Arrays.toString(arrayBubble));
        System.out.println("Time: " + Duration.between(bubbleNow, LocalTime.now()).toNanos());

        // QuickSort
        final LocalTime quickNow = LocalTime.now();
        final int[] arrayQuick = {33, 12, 45, 29, 21, 78, 10, 45, 99, 65, 55, 23, 34, 42, 3, 87, 66, 4, 69};

        System.out.println(Arrays.toString(arrayQuick));
        QuickSort.sort(arrayQuick, 0, arrayQuick.length - 1);
        System.out.println(Arrays.toString(arrayQuick));
        System.out.println("Time: " + Duration.between(quickNow, LocalTime.now()).toNanos());

        // MergeSort
        final LocalTime mergeNow = LocalTime.now();
        final int[] arrayMerge = {33, 12, 45, 29, 21, 78, 10, 45, 99, 65, 55, 23, 34, 42, 3, 87, 66, 4, 69};

        System.out.println(Arrays.toString(arrayMerge));
        MergeSort.sort(arrayMerge, 0, arrayMerge.length - 1);
        System.out.println(Arrays.toString(arrayMerge));
        System.out.println("Time: " + Duration.between(mergeNow, LocalTime.now()).toNanos());
    }
}
