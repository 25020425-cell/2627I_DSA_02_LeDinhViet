import java.util.Scanner;

public class QuicksortInPlace {

    // Lomuto Partitioning: chốt là phần tử cuối A[high], trả về vị trí cuối cùng của chốt
    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, high);
        return i;
    }

    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            printArray(a); // in toàn bộ mảng sau mỗi lần partition
            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    static void printArray(int[] ar) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ar.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(ar[i]);
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];
        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }
        sc.close();

        quickSort(ar, 0, n - 1);
    }
}
