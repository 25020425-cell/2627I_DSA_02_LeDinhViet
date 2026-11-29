import java.util.HashSet;
import java.util.Scanner;

public class Pairs {

    // Đếm số cặp (a, b) có b - a = k, dùng HashSet: với mỗi x kiểm tra x + k có trong tập không
    static int countPairs(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
        }

        int count = 0;
        for (int x : arr) {
            if (set.contains(x + k)) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        System.out.println(countPairs(arr, k));
    }
}
