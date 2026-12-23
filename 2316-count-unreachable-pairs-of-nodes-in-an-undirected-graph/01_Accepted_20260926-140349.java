import java.util.*;

class Solution {

    public long countPairs(int n, int[][] edges) {

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        long answer = 0;
        long previous = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                long size = dfs(i, graph, visited);

                // Current component ke har node ka
                // previous components ke har node se pair banega
                answer += size * previous;

                previous += size;
            }
        }

        return answer;
    }

    private long dfs(int node,
                     List<Integer>[] graph,
                     boolean[] visited) {

        visited[node] = true;

        long size = 1;

        for (int next : graph[node]) {

            if (!visited[next]) {
                size += dfs(next, graph, visited);
            }
        }

        return size;
    }
}