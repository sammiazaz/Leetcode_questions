class Solution {

    int[] parent;

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                // Would merging these groups violate a restriction?
                if ((pu == x && pv == y) ||
                    (pu == y && pv == x)) {

                    valid = false;
                    break;
                }
            }

            result[i] = valid;

            // Merge groups only if request is accepted
            if (valid) {
                parent[pu] = pv;
            }
        }

        return result;
    }

    // Find representative of a group
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}