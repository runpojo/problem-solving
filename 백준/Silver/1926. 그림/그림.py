import sys

input = sys.stdin.readline

dx = [1, 0, -1, 0]
dy = [0, 1, 0, -1]

n, m = map(int, input().split())
graph = [list(map(int, input().split())) for _ in range(n)]

paint_count = 0
max_size = 0

def dfs(start_x, start_y):
    stack = [(start_x, start_y)]
    count = 1

    while stack:
        x, y = stack.pop()
        graph[x][y] = 0

        for i in range(4):
            nx = x + dx[i]
            ny = y + dy[i]

            if 0 <= nx < n and 0 <= ny < m and graph[nx][ny] == 1:
                stack.append((nx, ny))
                graph[nx][ny] = 0
                count += 1

    return count

for i in range(n):
    for j in range(m):
        if graph[i][j] == 1:
            paint_count += 1
            max_size = max(max_size, dfs(i, j))

print(paint_count)
print(max_size)