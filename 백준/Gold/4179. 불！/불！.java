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
  private static int n, m;
  private static char[][] board;
  private static int[][] fireBoard;
  private static int[][] visitCount;

  private static int[] dx = { 1, 0, -1, 0 };
  private static int[] dy = { 0, 1, 0, -1 };

  public static void main(String[] args) throws IOException {
    setUp();

    List<Node> fireStart = new ArrayList<>();
    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < m + 1; j++) {
        if (board[i][j] == 'F') {
          fireStart.add(new Node(i, j));
        }
      }
    }

    markFireVisitCount(fireStart);

    Node start = findStart();
    visitCount[start.y][start.x] = 1;

    int answer = bfs(start);
    if (answer == -1) {
      sb.append("IMPOSSIBLE");
    } else {
      sb.append(answer);
    }

    output();
  }

  private static int bfs(Node start) {
    Deque<Node> que = new ArrayDeque<>();
    que.add(start);

    while (!que.isEmpty()) {
      Node curr = que.poll();

      for (int i = 0; i < 4; i++) {
        int nx = curr.x + dx[i];
        int ny = curr.y + dy[i];

        if (isOut(ny, nx)) {
          return visitCount[curr.y][curr.x];
        }

        if (!checkRange(ny, nx)) {
          continue;
        }

        if (visitCount[ny][nx] == 0 && board[ny][nx] != '#') {
          if (fireBoard[ny][nx] == 0
              || (fireBoard[ny][nx] != 0 && visitCount[curr.y][curr.x] + 1 < fireBoard[ny][nx])) {
            visitCount[ny][nx] = visitCount[curr.y][curr.x] + 1;
            que.add(new Node(ny, nx));
          }

        }
      }
    }

    return -1;
  }

  private static boolean isOut(int y, int x) {
    return y == 0 || y == n + 1 || x == 0 || x == m + 1;
  }

  private static Node findStart() {
    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < m + 1; j++) {
        if (board[i][j] == 'J') {
          return new Node(i, j);
        }
      }
    }
    return new Node(-1, -1);
  }

  private static void markFireVisitCount(List<Node> fireStart) {
    Deque<Node> que = new ArrayDeque<>();
    for (Node node : fireStart) {
      fireBoard[node.y][node.x] = 1;
      que.add(node);
    }

    while (!que.isEmpty()) {
      Node curr = que.poll();

      for (int i = 0; i < 4; i++) {
        int nx = curr.x + dx[i];
        int ny = curr.y + dy[i];

        if (!checkRange(ny, nx)) {
          continue;
        }

        if (fireBoard[ny][nx] == 0 && board[ny][nx] != '#') {
          fireBoard[ny][nx] = fireBoard[curr.y][curr.x] + 1;
          que.add(new Node(ny, nx));
        }
      }

    }

  }

  private static boolean checkRange(int y, int x) {
    return 1 <= y && y < n + 1 && 1 <= x && x < m + 1;
  }

  private static void setUp() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    m = Integer.parseInt(st.nextToken());
    board = new char[n + 2][m + 2];
    for (int i = 1; i < n + 1; i++) {
      String line = br.readLine();
      for (int j = 1; j < m + 1; j++) {
        board[i][j] = line.charAt(j - 1);
      }
    }
    fireBoard = new int[n + 2][m + 2];
    visitCount = new int[n + 2][m + 2];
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
