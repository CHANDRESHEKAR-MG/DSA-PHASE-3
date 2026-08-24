import java.util.Arrays;

public class HeapSortLearning {
    public static void heapSort(int[] values) {
        System.out.println("Original array: " + Arrays.toString(values));

        // Build a max-heap. Leaves are already valid heaps.
        for (int parent = values.length / 2 - 1; parent >= 0; parent--) {
            heapify(values, values.length, parent);
        }
        System.out.println("After building max-heap: " + Arrays.toString(values));

        // Move the largest root to the end and shrink the unsorted heap.
        for (int last = values.length - 1; last > 0; last--) {
            swap(values, 0, last);
            heapify(values, last, 0);
            System.out.println("After placing index " + last + ": " + Arrays.toString(values));
        }
    }

    private static void heapify(int[] values, int heapSize, int parent) {
        while (true) {
            int leftChild = parent * 2 + 1;
            int rightChild = parent * 2 + 2;
            int largest = parent;

            if (leftChild < heapSize && values[leftChild] > values[largest]) {
                largest = leftChild;
            }
            if (rightChild < heapSize && values[rightChild] > values[largest]) {
                largest = rightChild;
            }
            if (largest == parent) {
                return;
            }

            swap(values, parent, largest);
            parent = largest;
        }
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    public static void main(String[] args) {
        int[] values = {40, 10, 30, 5, 20, 1};

        System.out.println("Heap sort uses a max-heap to sort in ascending order.");
        System.out.println("Time complexity: O(n log n), extra space: O(1).\n");
        heapSort(values);
        System.out.println("Sorted array: " + Arrays.toString(values));
    }
}