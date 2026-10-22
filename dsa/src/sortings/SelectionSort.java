
package sortings;

import java.util.Arrays;

public class SelectionSort {

    static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 15, 11, 3, 1, 15, 4, 18, 25, 21};

        System.out.println("Before sorting: " + Arrays.toString(arr));

        selectionSort(arr);

        System.out.println("After sorting:  " + Arrays.toString(arr));
    }
}
