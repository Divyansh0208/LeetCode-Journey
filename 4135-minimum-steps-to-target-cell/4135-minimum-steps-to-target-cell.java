class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int[][] dist = new int[grid.length][grid[0].length];
        for (int[] row : dist) Arrays.fill(row, -1);
        Queue<int[]> q = new ArrayDeque<>();
        dist[target[0]][target[1]] = 1;
        q.offer(new int[]{target[0], target[1]});
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1];
            int cm = grid[r][c];
            for (int i = 0; i < 4; ++i) {
                if ((cm & (1 << i)) == 0) continue;
                int nr = r + dirs[i][0], nc = c + dirs[i][1];
                if (nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length) return dist[r][c];
                if (dist[nr][nc] == -1) {
                    dist[nr][nc] = 1 + dist[r][c];
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return -1;
    }
}