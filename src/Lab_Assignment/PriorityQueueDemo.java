package Lab_Assignment;

class MinHeapPriorityQueue {

    private int[] heap;
    private int size;
    private int capacity;

    public MinHeapPriorityQueue(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void insert(int item) {
        if (size == capacity) {
            System.out.println("Priority Queue is full");
            return;
        }

        heap[size] = item;
        int current = size;
        size++;

        while (current > 0 && heap[current] < heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    public int deleteMin() {
        if (isEmpty()) {
            System.out.println("Priority Queue is empty");
            return -1;
        }

        int min = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);
        return min;
    }

    private void heapify(int index) {

        int smallest = index;
        int left = leftChild(index);
        int right = rightChild(index);

        if (left < size && heap[left] < heap[smallest]) {
            smallest = left;
        }

        if (right < size && heap[right] < heap[smallest]) {
            smallest = right;
        }

        if (smallest != index) {
            swap(index, smallest);
            heapify(smallest);
        }
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int leftChild(int index) {
        return 2 * index + 1;
    }

    private int rightChild(int index) {
        return 2 * index + 2;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}

public class PriorityQueueDemo {

    public static void main(String[] args) {

        MinHeapPriorityQueue pq = new MinHeapPriorityQueue(10);

        pq.insert(1);
        pq.insert(3);
        pq.insert(5);
        pq.insert(2);

        while (!pq.isEmpty()) {
            System.out.println("Deleted: " + pq.deleteMin());
        }
    }
}

