import java.util.Arrays;

public class MinHeapLearning {
    private int[] heap = new int[10];
    private int size;

    public void insert(int value) {
        ensureCapacity();
        heap[size] = value;// Insert the new value at the end of the heap
        int current = size;  //{40, 10, 30, 5, 20, 1};
        size++;

        while (current > 0) {// While the current index is not the root
            int parent = (current - 1) / 2;// Calculate the parent index
            if (heap[parent] <= heap[current]) {// If the parent is less than or equal to the current value, the min-heap property is satisfied
                break;
            }
            swap(parent, current);
            current = parent;
        }
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[0];
    }

    public int removeMin() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        int minimum = heap[0];
        heap[0] = heap[size - 1];
        size--;

        int current = 0;
        while (true) {
            int leftChild = current * 2 + 1;
            int rightChild = current * 2 + 2;
            int smallerChild = current;

            if (leftChild < size && heap[leftChild] < heap[smallerChild]) {
                smallerChild = leftChild;
            }
            if (rightChild < size && heap[rightChild] < heap[smallerChild]) {
                smallerChild = rightChild;
            }
            if (smallerChild == current) {
                break;
            }
            swap(current, smallerChild);
            current = smallerChild;
        }
        return minimum;
    }

    public void printHeap() {
        System.out.println(Arrays.toString(Arrays.copyOf(heap, size)));
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);//if array is full, double the size of the array
        }
    }

    private void swap(int first, int second) {
        int temporary = heap[first];
        heap[first] = heap[second];
        heap[second] = temporary;
    }

    public static void main(String[] args) {
        MinHeapLearning minHeap = new MinHeapLearning();
        int[] values = {40, 10, 30, 5, 20, 1};

        System.out.println("A min-heap keeps the smallest value at index 0.");
        System.out.println("For index i: parent=(i-1)/2, left=2*i+1, right=2*i+2.");
        System.out.println();

        for (int value : values) {
            System.out.println("Insert " + value);
            minHeap.insert(value);
            minHeap.printHeap();
        }

        System.out.println("\nSmallest value (peek): " + minHeap.peek());
        System.out.println("Removing values always gives sorted order:");
        while (minHeap.size > 0) {
            System.out.print(minHeap.removeMin() + " ");
        }
        System.out.println();
          
    }
}