class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dis = new int[n][n];
        for (int[] ds : dis) {
            Arrays.fill(ds, (int) 1e4 + 1);
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            dis[u][v] = wt;
            dis[v][u] = wt;
        }

        for (int i = 0; i < n; i++) {
            dis[i][i] = 0;
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dis[i][k] == (int) 1e4 + 1 || dis[k][j] == (int) 1e4 + 1) {
                        continue;
                    } else {
                        dis[i][j] = Math.min(dis[i][j], dis[i][k] + dis[k][j]);
                    }
                }
            }
        }

        int cityNo = -1;
        int noCity = n;
        for (int i = 0; i < n; i++) {
            int temp = 0;
            for (int adj = 0; adj < n; adj++) {
                if (dis[i][adj] <= distanceThreshold) {
                    temp++;
                }
            }
            if (temp <= noCity) {
                cityNo = i;
                noCity = temp;
            }
        }

        return cityNo;
    }
}