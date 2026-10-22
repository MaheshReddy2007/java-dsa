
package sortings;

import java.util.Arrays;

public class InsertionSort {

    static void insertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 15, 11, 3, 1, 15, 4, 18, 25, 21};

        System.out.println("Before sorting: " + Arrays.toString(arr));

        insertionSort(arr);

        System.out.println("After sorting:  " + Arrays.toString(arr));
    }
}
