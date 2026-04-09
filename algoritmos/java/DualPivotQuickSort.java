package algoritmos.java;

public class DualPivotQuickSort {
    public static void sort(int[] arr, int low, int high) {
        if (low < high) {
            int[] piv = partition(arr, low, high);
            sort(arr, low, piv[0] - 1);
            sort(arr, piv[0] + 1, piv[1] - 1);
            sort(arr, piv[1] + 1, high);
        }
    }

    private static int[] partition(int[] arr, int low, int high) {
        if (arr[low] > arr[high]) { int t = arr[low]; arr[low] = arr[high]; arr[high] = t; }
        int j = low + 1, g = high - 1, k = low + 1, p = arr[low], q = arr[high];
        while (k <= g) {
            if (arr[k] < p) { int t = arr[k]; arr[k] = arr[j]; arr[j] = t; j++; }
            else if (arr[k] >= q) {
                while (arr[g] > q && k < g) g--;
                int t = arr[k]; arr[k] = arr[g]; arr[g] = t; g--;
                if (arr[k] < p) { t = arr[k]; arr[k] = arr[j]; arr[j] = t; j++; }
            }
            k++;
        }
        j--; g++;
        int t = arr[low]; arr[low] = arr[j]; arr[j] = t;
        t = arr[high]; arr[high] = arr[g]; arr[g] = t;
        return new int[]{j, g};
    }
}
