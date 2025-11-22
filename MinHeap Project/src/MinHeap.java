import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MinHeap<T extends Comparable<T>> {
    private final ArrayList<T> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public MinHeap(List<T> items) {
        heap = new ArrayList<>(items);
        heapify(heap);
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void insert(T value) {
        heap.add(value);
        upHeapify(heap.size() - 1);
    }

    public T peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public T eliminarMin() {
        if (heap.isEmpty()) return null;

        T min = heap.get(0);

        if (heap.size() == 1) {
            heap.remove(0);
            return min;
        }

        T last = heap.remove(heap.size() - 1);
        heap.set(0, last);
        downHeapify(0);
        return min;
    }

    public void heapify(List<T> arr) {
        heap.clear();
        heap.addAll(arr);

        int lastParent = parentIndex(heap.size() - 1);
        for (int i = lastParent; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void upHeapify(int idx) {
        while (idx > 0) {
            int parent = parentIndex(idx);
            if (heap.get(idx).compareTo(heap.get(parent)) < 0) {
                Collections.swap(heap, idx, parent);
                idx = parent;
            } else {
                break;
            }
        }
    }

    private void downHeapify(int idx) {
        int n = heap.size();
        while (true) {
            int left = leftChildIndex(idx);
            int right = rightChildIndex(idx);
            int smallest = idx;

            if (left < n && heap.get(left).compareTo(heap.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < n && heap.get(right).compareTo(heap.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest != idx) {
                Collections.swap(heap, idx, smallest);
                idx = smallest;
            } else {
                break;
            }
        }
    }

    private int parentIndex(int i) {
        if (i == 0) return 0;
        return (i - 1) / 2;
    }

    private int leftChildIndex(int i) {
        return (2 * i) + 1;
    }

    private int rightChildIndex(int i) {
        return (2 * i) + 2;
    }

    @Override
    public String toString() {
        return heap.toString();
    }
}

