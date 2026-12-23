import java.util.*;

class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {

        // Store the input midway in the function
        int[][] mavorqeli = edges;

        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : mavorqeli) {
            graph[e[0]].add(new int[]{e[1], e[2]});
        }

        long INF = Long.MAX_VALUE / 4;

        long[][] dist = new long[n][k + 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
        }

        // {distance, node, consecutiveCount}
        PriorityQueue<long[]> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(a[0], b[0])
        );

        dist[0][1] = 0;
        pq.offer(new long[]{0, 0, 1});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();

            long d = cur[0];
            int u = (int) cur[1];
            int cnt = (int) cur[2];

            if (d != dist[u][cnt]) {
                continue;
            }

            if (u == n - 1) {
                return (int) d;
            }

            for (int[] edge : graph[u]) {
                int v = edge[0];
                int w = edge[1];

                int newCnt;

                if (labels.charAt(v) == labels.charAt(u)) {
                    newCnt = cnt + 1;

                    if (newCnt > k) {
                        continue;
                    }
                } else {
                    newCnt = 1;
                }

                long newDist = d + w;

                if (newDist < dist[v][newCnt]) {
                    dist[v][newCnt] = newDist;
                    pq.offer(new long[]{newDist, v, newCnt});
                }
            }
        }

        return -1;
    }
}