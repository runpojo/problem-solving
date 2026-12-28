import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

  private static StringBuilder sb = new StringBuilder();
  private static int m, n, h;
  private static int[][][] board;
  private static int[][][] dist;

  private static int[] dx = { 1, 0, -1, 0, 0, 0 };
  private static int[] dy = { 0, 1, 0, -1, 0, 0 };
  private static int[] dz = { 0, 0, 0, 0, 1, -1 };

  public static void main(String[] args) throws IOException {
    setUp();

    List<Node> tomatos = new ArrayList<>();
    int emptyCount = 0;
    for (int i = 0; i < h; i++) {
      for (int j = 0; j < n; j++) {
        for (int k = 0; k < m; k++) {
          if (board[i][j][k] == 1) {
            tomatos.add(new Node(k, j, i));
          }
          if (board[i][j][k] == 0) {
            emptyCount++;
          }
        }
      }
    }

    if (emptyCount == 0) {
      sb.append(0);
    } else {
      bfs(tomatos);
      sb.append(count());
    }

    output();
  }

  private static int count() {
    int maxDate = 0;
    for (int i = 0; i < h; i++) {
      for (int j = 0; j < n; j++) {
        for (int k = 0; k < m; k++) {
          if (board[i][j][k] == 0 && dist[i][j][k] == 0) {
            return -1;
          }
          maxDate = Math.max(maxDate, dist[i][j][k]);
        }
      }
    }

    return maxDate - 1;
  }

  private static void bfs(List<Node> startList) {
    Deque<Node> que = new ArrayDeque<>();
    for (Node start : startList) {
      que.add(start);
      dist[start.z][start.y][start.x] = 1;
    }

    while (!que.isEmpty()) {
      Node cur = que.poll();

      for (int i = 0; i < 6; i++) {
        int nx = cur.x + dx[i];
        int ny = cur.y + dy[i];
        int nz = cur.z + dz[i];

        if (!checkRange(nx, ny, nz)) {
          continue;
        }

        if (dist[nz][ny][nx] == 0 && board[nz][ny][nx] == 0) {
          que.add(new Node(nx, ny, nz));
          dist[nz][ny][nx] = dist[cur.z][cur.y][cur.x] + 1;
        }

      }
    }
  }

  private static boolean checkRange(int x, int y, int z) {
    return 0 <= x && x < m && 0 <= y && y < n && 0 <= z && z < h;
  }

  private static void setUp() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    m = Integer.parseInt(st.nextToken());
    n = Integer.parseInt(st.nextToken());
    h = Integer.parseInt(st.nextToken());
    board = new int[h][n][m];
    dist = new int[h][n][m];
    for (int i = 0; i < h; i++) {
      for (int j = 0; j < n; j++) {
        st = new StringTokenizer(br.readLine());
        for (int k = 0; k < m; k++) {
          board[i][j][k] = Integer.parseInt(st.nextToken());
        }
      }
    }
  }

  private static void output() throws IOException {
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }

  private static class Node {
    int x;
    int y;
    int z;

    public Node(int x, int y, int z) {
      this.x = x;
      this.y = y;
      this.z = z;
    }
  }

}
