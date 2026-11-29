
class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check every restriction
            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                // Would merging these groups violate a restriction?
                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                ans[i] = true;
            }
        }

        return ans;
    }
}
