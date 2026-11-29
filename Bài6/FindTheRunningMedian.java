import java.util.Locale;
import java.util.Scanner;
import java.util.TreeSet;

public class FindTheRunningMedian {

    // Mỗi phần tử gồm giá trị và thứ tự nhập, để các số bằng nhau vẫn phân biệt được trong TreeSet
    static class Element implements Comparable<Element> {
        final int value;
        final int order;

        Element(int value, int order) {
            this.value = value;
            this.order = order;
        }

        @Override
        public int compareTo(Element o) {
            if (value != o.value) return Integer.compare(value, o.value);
            return Integer.compare(order, o.order);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        TreeSet<Element> set = new TreeSet<>();
        Element mid = null; // luôn trỏ tới phần tử giữa (nếu số phần tử chẵn thì là phần tử giữa bên trái)
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            Element x = new Element(sc.nextInt(), i);
            int sizeBefore = set.size();
            set.add(x);

            if (mid == null) {
                mid = x;
            } else if (sizeBefore % 2 == 0) {
                // Số phần tử chuyển chẵn -> lẻ: x lớn hơn mid thì mid dịch sang phải
                if (x.compareTo(mid) > 0) mid = set.higher(mid);
            } else {
                // Số phần tử chuyển lẻ -> chẵn: x nhỏ hơn mid thì mid dịch sang trái
                if (x.compareTo(mid) < 0) mid = set.lower(mid);
            }

            double median;
            if (set.size() % 2 == 1) {
                median = mid.value;
            } else {
                median = (mid.value + set.higher(mid).value) / 2.0;
            }
            sb.append(String.format(Locale.US, "%.1f", median)).append('\n');
        }
        sc.close();

        System.out.print(sb);
    }
}
