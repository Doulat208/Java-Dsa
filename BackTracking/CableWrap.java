import java.util.*;

public class CableWrap {
    static int n, m;
    static char[][] grid;
    static int[][] dist;

    // Directions: up, down, left, right
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static boolean inBounds(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: N, M
        n = sc.nextInt();
        m = sc.nextInt();
        sc.nextLine(); // consume newline

        grid = new char[n][m];

        // Read grid lines (remove spaces if present)
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().replace(" ", "");
            grid[i] = line.toCharArray();
        }

        // Distance array (min switches)
        dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        // Deque for 0-1 BFS
        Deque<int[]> dq = new ArrayDeque<>();

        // Initialize BFS from all edge 'C' cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'C' && (i == 0 || j == 0 || i == n - 1 || j == m - 1)) {
                    dist[i][j] = 0;
                    dq.add(new int[]{i, j});
                }
            }
        }

        int ans = Integer.MAX_VALUE;

        // 0-1 BFS traversal
        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int r = cur[0], c = cur[1];
            int d = dist[r][c];

            // If we reached another edge with a non-zero cost, consider it a valid unwrapping path
            if ((r == 0 || c == 0 || r == n - 1 || c == m - 1) && d > 0) {
                ans = Math.min(ans, d);
            }

            // Explore neighbors
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (!inBounds(nr, nc)) continue;
                if (grid[nr][nc] == '.') continue;

                int nd = d;
                // Crossing a rod → potential switch required
                if (grid[nr][nc] == 'R') nd = d + 1;

                // Relaxation step
                if (nd < dist[nr][nc]) {
                    dist[nr][nc] = nd;
                    if (nd == d) dq.addFirst(new int[]{nr, nc});
                    else dq.addLast(new int[]{nr, nc});
                }
            }
        }

        // If not found, means no switches required
        if (ans == Integer.MAX_VALUE) ans = 0;

        // Output
        System.out.println(ans);
    }
}
