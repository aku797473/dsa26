import java.util.*;

class Solution {
    public int countPaths(int n, int[][] roads) {

        // Adjacency list
        List<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int time = road[2];

            graph[u].add(new int[]{v, time});
            graph[v].add(new int[]{u, time});
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        long[] ways = new long[n];

        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        // {node, distance}
        pq.offer(new long[]{0, 0});

        long MOD = 1_000_000_007;

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long currDist = curr[1];

            // Old/stale entry
            if (currDist > dist[node]) {
                continue;
            }

            for (int[] edge : graph[node]) {

                int next = edge[0];
                int time = edge[1];

                long newDist = currDist + time;

                // New shortest path
                if (newDist < dist[next]) {

                    dist[next] = newDist;
                    ways[next] = ways[node];

                    pq.offer(new long[]{next, newDist});
                }

                // Another shortest path
                else if (newDist == dist[next]) {

                    ways[next] =
                        (ways[next] + ways[node]) % MOD;
                }
            }
        }

        return (int) ways[n - 1];
    }
}