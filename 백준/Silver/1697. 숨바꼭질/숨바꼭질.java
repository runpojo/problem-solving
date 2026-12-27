import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {

  private static StringBuilder sb = new StringBuilder();
  private static int n, k;
  private static int[] dist;

  public static void main(String[] args) throws IOException {
    setUp();

    int answer = bfs();
    sb.append(answer);

    output();
  }

  private static int bfs() {
    Deque<Integer> que = new ArrayDeque<>();
    que.add(n);
    dist[n] = 1;

    while (!que.isEmpty()) {
      int curr = que.poll();

      int[] nextList = new int[] { curr - 1, curr + 1, 2 * curr };
      for (int next : nextList) {
        if (0 <= next && next < 100_001 && dist[next] == 0) {
          que.add(next);
          dist[next] = dist[curr] + 1;

          if (next == k) {
            return dist[next] - 1;
          }
        }
      }
    }

    return 0;
  }

  private static void setUp() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    k = Integer.parseInt(st.nextToken());
    dist = new int[100_001];
  }

  private static void output() throws IOException {
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }

}
