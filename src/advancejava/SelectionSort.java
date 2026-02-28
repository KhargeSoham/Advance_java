package advancejava;

public class SelectionSort {
	public static void main(String[] args) {
		int[] a = { 10, 1, 3, 2, 4, 5 };
		int size = 6;

		for (int i = 0; i < size - 1; i++) {
			int minindex = i;
			for (int j = i + 1; j < size; j++) {
				if (a[minindex] > a[j]) {
					int temp = a[minindex];
					a[minindex] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int j : a) {
			System.out.println(j);
	

		}
	}
}
