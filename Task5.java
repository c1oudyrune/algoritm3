import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Task5 {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(in.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        char[][] g = new char[n][];
        int sx = -1, sy = -1, tx = -1, ty = -1;
        for (int i = 0; i < n; i++) {
            g[i] = in.readLine().trim().toCharArray();
            for (int j = 0; j < m; j++) {
                if (g[i][j] == 'S') {
                    sx = i;
                    sy = j;
                } else if (g[i][j] == 'T') {
                    tx = i;
                    ty = j;
                }
            }
        }

        int cells = n * m;
        int[] dist = new int[(1 << 10) * cells];
        Arrays.fill(dist, -1);

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        ArrayDeque<Integer> q = new ArrayDeque<>();
        int startState = sx * m + sy;
        dist[startState] = 0;
        q.add(startState);

        while (!q.isEmpty()) {
            int cur = q.poll();
            int mask = cur / cells;
            int idx = cur % cells;
            int x = idx / m;
            int y = idx % m;

            if (x == tx && y == ty) {
                System.out.println(dist[cur]);
                return;
            }

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];
                if (nx < 0 || nx >= n || ny < 0 || ny >= m) {
                    continue;
                }
                char c = g[nx][ny];
                if (c == '#') {
                    continue;
                }
                int nmask = mask;
                if (c >= 'A' && c <= 'J') {
                    int bit = 1 << (c - 'A');
                    if ((mask & bit) == 0) {
                        continue;
                    }
                } else if (c >= 'a' && c <= 'j') {
                    nmask = mask | (1 << (c - 'a'));
                }

                int ns = nmask * cells + (nx * m + ny);
                if (dist[ns] != -1) {
                    continue;
                }
                dist[ns] = dist[cur] + 1;
                q.add(ns);
            }
        }

        System.out.println(-1);
    }
}