package Lab_Assignment;
import java.util.Random;
public class SortingPerformance {
	static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
   static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int size = 1000;
        Random random = new Random();
        int[] arr1 = new int[size];
        int[] arr2 = new int[size];
        int[] arr3 = new int[size];

        for (int i = 0; i < size; i++) {
            int value = random.nextInt(100);
            arr1[i] = value;
            arr2[i] = value;
            arr3[i] = value;
        }
        long startTime = System.nanoTime();
        selectionSort(arr1);
        long selectionTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        bubbleSort(arr2);
        long bubbleTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        insertionSort(arr3);
        long insertionTime = System.nanoTime() - startTime;
             
        System.out.println("Bubble Sort Time (ns): " + bubbleTime);
        System.out.println("Insertion Sort Time (ns): " + insertionTime);
        System.out.println("Selection Sort Time (ns): " + selectionTime);
    }
}
