class Solution {
    public int minCost(int n, int[][] edges) {
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph[u].add(new int[]{v, w});
            graph[v].add(new int[]{u, 2 * w});
        }
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        dist[0] = 0;
        pq.offer(new long[]{0, 0});
        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            int node = (int) curr[0];
            long cost = curr[1];
            if (cost != dist[node]) continue;
            if (node == n - 1) return (int) cost;
            for (int[] next : graph[node]) {
                int neighbor = next[0];
                long newCost = cost + next[1];
                if (newCost < dist[neighbor]) {
                    dist[neighbor] = newCost;
                    pq.offer(new long[]{neighbor, newCost});
                }
            }
        }
        return -1;
    }
}