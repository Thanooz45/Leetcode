class Solution {
    public static void bfs(int[][] arr, int st, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(st);
        vis[st] = true;

        while (!q.isEmpty()) {
            int ele = q.poll();
            for (int next = 0; next < arr[ele].length; next++) {
                if (arr[ele][next] == 1 && !vis[next]) {
                    q.add(next);
                    vis[next] = true;
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int c = 0;
        int n = isConnected.length;
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                bfs(isConnected, i, vis);
                c++;
            }
        }
        return c;
    }
}