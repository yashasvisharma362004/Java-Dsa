import java.util.*;

public class quicksort {
    // Partition function
    public static int partition(int[] arr, int l, int h) {
        int pivot = arr[l]; // Choose the first element as pivot
        int i = l;
        int j = h;

        while (i < j) {
            // Find element larger than pivot from the left
            while (i <= h && arr[i] <= pivot) {
                i++;
            }
            // Find element smaller than or equal to pivot from the right
            while (arr[j] > pivot) {
                j--;
            }
            if (i < j) {
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap pivot with arr[j]
        int temp = arr[l];
        arr[l] = arr[j];
        arr[j] = temp;

        return j; 
    }

    public static void quickSort(int arr[], int l, int h) {
        if (l < h) {
            int j = partition(arr, l, h); // Partition the array
            quickSort(arr, l, j - 1);     // Sort the left subarray
            quickSort(arr, j + 1, h);     // Sort the right subarray
        }
    }    public static void main(String[] args) {
        int arr[] = {10, 7, 8, 9, 1, 5};
        int n = arr.length;

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        quickSort(arr, 0, n - 1);

        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));
    }
}
