package algoritmos.java;

public class ShakerSort {
    public static void sort(int a[]) {
        boolean swapped = true; int start = 0, end = a.length;
        while (swapped) {
            swapped = false;
            for (int i = start; i < end - 1; ++i) {
                if (a[i] > a[i + 1]) { int temp = a[i]; a[i] = a[i+1]; a[i+1] = temp; swapped = true; }
            }
            if (!swapped) break;
            swapped = false; end--;
            for (int i = end - 1; i >= start; i--) {
                if (a[i] > a[i + 1]) { int temp = a[i]; a[i] = a[i+1]; a[i+1] = temp; swapped = true; }
            }
            start++;
        }
    }
}
