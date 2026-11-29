import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.PriorityQueue;

public class DijkstraShortestReach2 {

    // Cách 1: hàng ưu tiên nhỏ nhất + mảng visited; tìm được đường mới thì cứ thêm vào hàng,
    // khi lấy ra mà đỉnh đã được chọn trước đó thì bỏ qua
    static long[] dijkstra(int n, int[] head, int[] next, int[] to, int[] w, int s) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[n + 1];

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        dist[s] = 0;
        pq.add(new long[]{0, s}); // {khoảng cách, đỉnh}

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int u = (int) cur[1];
            if (visited[u]) continue;
            visited[u] = true;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (!visited[v] && dist[u] + w[e] < dist[v]) {
                    dist[v] = dist[u] + w[e];
                    pq.add(new long[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        in.nextToken();
        int t = (int) in.nval;
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            in.nextToken();
            int n = (int) in.nval;
            in.nextToken();
            int m = (int) in.nval;

            // Danh sách kề lưu bằng mảng (head/next) để tiết kiệm bộ nhớ; đồ thị vô hướng nên mỗi cạnh lưu 2 chiều
            int[] head = new int[n + 1];
            Arrays.fill(head, -1);
            int[] next = new int[2 * m];
            int[] to = new int[2 * m];
            int[] w = new int[2 * m];
            int cnt = 0;

            for (int i = 0; i < m; i++) {
                in.nextToken();
                int x = (int) in.nval;
                in.nextToken();
                int y = (int) in.nval;
                in.nextToken();
                int r = (int) in.nval;

                to[cnt] = y; w[cnt] = r; next[cnt] = head[x]; head[x] = cnt++;
                to[cnt] = x; w[cnt] = r; next[cnt] = head[y]; head[y] = cnt++;
            }
            in.nextToken();
            int s = (int) in.nval;

            long[] dist = dijkstra(n, head, next, to, w, s);

            boolean first = true;
            for (int v = 1; v <= n; v++) {
                if (v == s) continue;
                if (!first) sb.append(' ');
                sb.append(dist[v] == Long.MAX_VALUE ? -1 : dist[v]);
                first = false;
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
