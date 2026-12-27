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
  private static int n, m, k;
  private static int[][] board;
  private static boolean[][] isVisited;

  private static int[] dx = { 1, 0, -1, 0 };
  private static int[] dy = { 0, 1, 0, -1 };

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;

    int tcs = Integer.parseInt(br.readLine());
    for (int tc = 0; tc < tcs; tc++) {
      st = new StringTokenizer(br.readLine());
      m = Integer.parseInt(st.nextToken());
      n = Integer.parseInt(st.nextToken());
      k = Integer.parseInt(st.nextToken());
      board = new int[n][m];
      isVisited = new boolean[n][m];
      for (int i = 0; i < k; i++) {
        st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());

        board[y][x] = 1;
      }

      int answer = 0;
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
          if (board[i][j] == 1 && !isVisited[i][j]) {
            mark(i, j);
            answer++;
          }
        }
      }

      sb.append(answer).append("\n");
    }

    output();
  }

  private static void mark(int y, int x) {
    Deque<Node> que = new ArrayDeque<>();
    que.add(new Node(y, x));
    isVisited[y][x] = true;

    while (!que.isEmpty()) {
      Node cur = que.poll();

      for (int i = 0; i < 4; i++) {
        int nx = cur.x + dx[i];
        int ny = cur.y + dy[i];

        if (!checkRange(ny, nx)) {
          continue;
        }

        if (board[ny][nx] == 1 && !isVisited[ny][nx]) {
          que.add(new Node(ny, nx));
          isVisited[ny][nx] = true;
        }
      }

    }

  }

  private static boolean checkRange(int y, int x) {
    return 0 <= y && y < n && 0 <= x && x < m;
  }

  private static void output() throws IOException {
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }

  private static class Node {
    int y;
    int x;

    public Node(int y, int x) {
      this.y = y;
      this.x = x;
    }
  }

}
