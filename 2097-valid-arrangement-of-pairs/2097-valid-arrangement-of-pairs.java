import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }

        // Start node: out - in == 1 (Euler path); otherwise any node (Euler circuit)
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : deg.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        // Iterative Hierholzer
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> adj = graph.get(u);
            if (adj != null && !adj.isEmpty()) {
                stack.push(adj.poll());
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);

        int n = pairs.length;
        int[][] res = new int[n][2];
        for (int i = 0; i < n; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}