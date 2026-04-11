package main;

// UC16 - Sort Passenger Bogies by Capacity (Bubble Sort)
public class UC16_BubbleSortBogieCapacity {

    // Reusable bubble sort method (in-place, ascending)
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp  = arr[j];
                    arr[j]    = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== UC16: Sort Bogie Capacities (Bubble Sort) ===");

        int[] capacities = { 72, 48, 64, 90, 36, 80 };

        System.out.print("Before sorting: ");
        printArray(capacities);

        bubbleSort(capacities);

        System.out.print("After sorting (ascending): ");
        printArray(capacities);

        System.out.println("Algorithm: Bubble Sort | Complexity: O(n²) | Arrays.sort() NOT used.");
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}

