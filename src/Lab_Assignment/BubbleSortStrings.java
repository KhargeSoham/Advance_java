package Lab_Assignment;

import java.util.Arrays;

public class BubbleSortStrings {

    public static void main(String[] args) {

    	 String[] arr = {"SOHAM", "UMESH", "NIRAJ"};

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSorted Array using Bubble Sort:");
        System.out.println(Arrays.toString(arr));

        String[] arr2 = {"SOHAM", "UMESH", "NIRAJ"};
        Arrays.sort(arr2);

        System.out.println("\nSorted Array using Arrays.sort():");
        System.out.println(Arrays.toString(arr2));
    }
}
