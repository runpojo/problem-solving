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
  private static int m, n;
  private static int[][] board;
  private static boolean[][] isVisited;

  private static int[] dx = { 1, 0, -1, 0 };
  private static int[] dy = { 0, 1, 0, -1 };

  public static void main(String[] args) throws IOException {
    setUp();

    int visitCount = 0;
    int blockCount = 0;

    Deque<Node> que = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (board[i][j] == 1) {
          que.add(new Node(i, j, 0));
          isVisited[i][j] = true;
          visitCount++;
        } else if (board[i][j] == -1) {
          blockCount++;
        }
      }
    }

    int answer = 0;

    while (!que.isEmpty()) {
      Node curr = que.poll();

      for (int i = 0; i < 4; i++) {
        int nx = curr.x + dx[i];
        int ny = curr.y + dy[i];

        if (!checkRange(ny, nx)) {
          continue;
        }

        if (board[ny][nx] == 0 && !isVisited[ny][nx]) {
          visitCount++;
          answer = Math.max(answer, curr.day + 1);
          que.add(new Node(ny, nx, curr.day + 1));
          isVisited[ny][nx] = true;
        }
      }

    }

    if (visitCount + blockCount == n * m) {
      sb.append(answer);
    } else {
      sb.append(-1);
    }

    output();
  }

  private static boolean checkRange(int y, int x) {
    return 0 <= y && y < n && 0 <= x && x < m;
  }

  private static class Node {
    int y;
    int x;
    int day;

    public Node(int y, int x, int day) {
      this.y = y;
      this.x = x;
      this.day = day;
    }
  }

  private static void setUp() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    m = Integer.parseInt(st.nextToken());
    n = Integer.parseInt(st.nextToken());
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
