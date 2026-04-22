import java.util.*;

public class CellGraph {

    private Map<String, List<String>> adj = new HashMap<>();
    private Map<String, Map<Character, Integer>> bfsCache = new HashMap<>();

    public CellGraph() {
        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                String node = r + "," + c;
                adj.put(node, new ArrayList<>());
                if (r > 0) adj.get(node).add((r - 1) + "," + c);
                if (r < Grid.SIZE - 1) adj.get(node).add((r + 1) + "," + c);
                if (c > 0) adj.get(node).add(r + "," + (c - 1));
                if (c < Grid.SIZE - 1) adj.get(node).add(r + "," + (c + 1));
            }
        }
    }

    public int bfs(Grid g, int r, int c, char col) {
        String key = r + "," + c;
        bfsCache.putIfAbsent(key, new HashMap<>());
        if (bfsCache.get(key).containsKey(col))
            return bfsCache.get(key).get(col);

        char[][] board = g.get();
        boolean[][] vis = new boolean[Grid.SIZE][Grid.SIZE];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});
        vis[r][c] = true;
        int cnt = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (String nb : adj.get(cur[0] + "," + cur[1])) {
                int nr = Integer.parseInt(nb.split(",")[0]);
                int nc = Integer.parseInt(nb.split(",")[1]);
                if (!vis[nr][nc] && board[nr][nc] == col) {
                    vis[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                    cnt++;
                }
            }
        }

        bfsCache.get(key).put(col, cnt);
        return cnt;
    }

    public void clearCache() {
        bfsCache.clear();
    }
}