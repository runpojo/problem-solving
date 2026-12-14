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
  private static int n, m;
  private static int[][] board;
  private static boolean[][] isVisited;

  private static int[] dx = { 1, 0, -1, 0 };
  private static int[] dy = { 0, 1, 0, -1 };

  public static void main(String[] args) throws IOException {
    setUp();

    int count = 0;
    int maxSize = 0;

    for (int y = 0; y < n; y++) {
      for (int x = 0; x < m; x++) {
        if (board[y][x] == 1 && !isVisited[y][x]) {
          count++;
          maxSize = Math.max(maxSize, bfs(y, x));
        }
      }
    }

    sb.append(count).append("\n");
    sb.append(maxSize);
    output();
  }

  private static int bfs(int startY, int startX) {
    Deque<Node> que = new ArrayDeque<>();
    que.add(new Node(startY, startX));
    isVisited[startY][startX] = true;

    int count = 1;

    while (!que.isEmpty()) {
      Node curr = que.poll();

      for (int i = 0; i < 4; i++) {
        int ny = curr.y + dy[i];
        int nx = curr.x + dx[i];

        if (!checkRange(ny, nx)) {
          continue;
        }

        if (board[ny][nx] == 1 && !isVisited[ny][nx]) {
          count++;
          isVisited[ny][nx] = true;
          que.add(new Node(ny, nx));
        }
      }

    }

    return count;
  }

  private static boolean checkRange(int y, int x) {
    return 0 <= y && y < n && 0 <= x && x < m;
  }

  private static class Node {
    int y;
    int x;

    public Node(int y, int x) {
      this.y = y;
      this.x = x;
    }
  }

  private static void setUp() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    m = Integer.parseInt(st.nextToken());
    board = new int[n][m];
    isVisited = new boolean[n][m];

    for (int i = 0; i < n; i++) {
      st = new StringTokenizer(br.readLine());
      for (int j = 0; j < m; j++) {
        board[i][j] = Integer.parseInt(st.nextToken());
      }
    }
  }

  private static void output() throws IOException {
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }

}
