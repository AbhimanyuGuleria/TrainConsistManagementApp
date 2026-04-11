package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// UC16 - Test: Bubble Sort Bogie Capacities
public class UC16_BubbleSortBogieCapacityTest {

    void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp   = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    @Test
    void testSortedAscendingOrder() {
        int[] caps = { 72, 48, 64, 90, 36, 80 };
        bubbleSort(caps);
        assertArrayEquals(new int[]{ 36, 48, 64, 72, 80, 90 }, caps, "Array should be sorted ascending");
    }

    @Test
    void testAlreadySortedArray() {
        int[] caps = { 10, 20, 30, 40 };
        bubbleSort(caps);
        assertArrayEquals(new int[]{ 10, 20, 30, 40 }, caps, "Already sorted array should remain unchanged");
    }

    @Test
    void testReverseSortedArray() {
        int[] caps = { 90, 72, 64, 48, 36 };
        bubbleSort(caps);
        assertArrayEquals(new int[]{ 36, 48, 64, 72, 90 }, caps, "Reverse sorted array should be sorted ascending");
    }

    @Test
    void testSingleElementArray() {
        int[] caps = { 42 };
        bubbleSort(caps);
        assertArrayEquals(new int[]{ 42 }, caps, "Single element array should not change");
    }

    @Test
    void testArrayWithDuplicates() {
        int[] caps = { 64, 48, 64, 72, 48 };
        bubbleSort(caps);
        assertArrayEquals(new int[]{ 48, 48, 64, 64, 72 }, caps, "Duplicates should be handled correctly");
    }

    @Test
    void testEmptyArray() {
        int[] caps = {};
        bubbleSort(caps);
        assertArrayEquals(new int[]{}, caps, "Empty array should remain empty");
    }
}

